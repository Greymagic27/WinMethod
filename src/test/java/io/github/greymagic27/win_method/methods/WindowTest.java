package io.github.greymagic27.win_method.methods;

import io.github.greymagic27.win_method.Win32Exception;
import io.github.greymagic27.win_method.WinDef.HWND;
import io.github.greymagic27.win_method.WinDef.LRESULT;
import io.github.greymagic27.win_method.WinDef.UINT;
import io.github.greymagic27.win_method.WinNT.LPCWSTR;
import io.github.greymagic27.win_method.platform.Kernel32;
import io.github.greymagic27.win_method.platform.User32;
import io.github.greymagic27.win_method.types.WinDef;
import io.github.greymagic27.win_method.types.WinUser;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WindowTest {
    private Thread windowThread;
    @TempDir
    private Path tempDir;

    @AfterEach
    void tearDown() {
        HWND hwnd = Window.getCurrentWindow();
        if (hwnd != null) User32.INSTANCE.DestroyWindow(hwnd);
        if (windowThread != null && windowThread.isAlive()) windowThread.interrupt();
        Window.reset();
    }

    private void createTestWindow(boolean richEdit) {
        CountDownLatch ready = new CountDownLatch(1);
        windowThread = new Thread(() -> {
            Window.createWindow(WinUser.Wndproc.defaultWndProc(), "Test", 800, 600, richEdit);
            Window.setWindowPosition(WindowPosition.CENTER);
            User32.INSTANCE.ShowWindow(Window.getCurrentWindow(), WinUser.SW_HIDE);
            ready.countDown();
            Window.start();
        });
        windowThread.setDaemon(true);
        windowThread.start();
        try {
            assertTrue(ready.await(2, TimeUnit.SECONDS));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
        assertNotNull(Window.getCurrentWindow());
    }

    @Test
    void testWindowCreation() {
        createTestWindow(false);
        HWND hwnd = Window.getCurrentWindow();
        assertNotNull(hwnd);
        assertNotEquals(0, hwnd.segment.address());
    }

    @Test
    void testAllWindowPositions() {
        createTestWindow(false);
        WinDef.RECT initial = new WinDef.RECT();
        User32.INSTANCE.GetWindowRect(Window.getCurrentWindow(), initial);
        int right = User32.INSTANCE.GetSystemMetrics(WinUser.SM_CXSCREEN) - (initial.right.intValue() - initial.left.intValue());
        int bottom = User32.INSTANCE.GetSystemMetrics(WinUser.SM_CYSCREEN) - (initial.bottom.intValue() - initial.top.intValue());
        int centerX = right / 2;
        int centerY = bottom / 2;
        record ExpectedPosition(int x, int y) {
        }
        for (WindowPosition position : WindowPosition.values()) {
            ExpectedPosition expected = switch (position) {
                case TOP_LEFT -> new ExpectedPosition(0, 0);
                case TOP -> new ExpectedPosition(centerX, 0);
                case TOP_RIGHT -> new ExpectedPosition(right, 0);
                case LEFT -> new ExpectedPosition(0, centerY);
                case CENTER -> new ExpectedPosition(centerX, centerY);
                case RIGHT -> new ExpectedPosition(right, centerY);
                case BOTTOM_LEFT -> new ExpectedPosition(0, bottom);
                case BOTTOM -> new ExpectedPosition(centerX, bottom);
                case BOTTOM_RIGHT -> new ExpectedPosition(right, bottom);
            };
            Window.setWindowPosition(position);
            WinDef.RECT rect = new WinDef.RECT();
            assertTrue(User32.INSTANCE.GetWindowRect(Window.getCurrentWindow(), rect).booleanValue(), "GetWindowRect failed for " + position);
            assertEquals(expected.x(), rect.left.intValue(), "Incorrect X position for " + position);
            assertEquals(expected.y(), rect.top.intValue(), "Incorrect Y position for " + position);
        }
    }

    @Test
    void testSetWindowPositionWithoutWindow() {
        assertThrows(IllegalStateException.class, () -> Window.setWindowPosition(WindowPosition.CENTER));
    }

    @Test
    void testSetWindowPositionNull() {
        createTestWindow(false);
        assertThrows(IllegalStateException.class, () -> Window.setWindowPosition(null));
    }

    @Test
    void testCustomWndProc() {
        AtomicBoolean called = new AtomicBoolean(false);
        CountDownLatch ready = new CountDownLatch(1);
        windowThread = new Thread(() -> {
            Window.createWindow((hWnd, uMsg, wParam, lParam) -> {
                if (uMsg.intValue() == WinUser.WM_CLOSE) {
                    called.set(true);
                    User32.INSTANCE.DestroyWindow(hWnd);
                    return new LRESULT(0);
                }
                return User32.INSTANCE.DefWindowProcW(hWnd, uMsg, wParam, lParam);
            }, "Custom WndProc Test", 800, 600, false);
            User32.INSTANCE.ShowWindow(Window.getCurrentWindow(), WinUser.SW_HIDE);
            ready.countDown();
            Window.start();
        });
        windowThread.setDaemon(true);
        windowThread.start();
        try {
            assertTrue(ready.await(2, TimeUnit.SECONDS));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
        User32.INSTANCE.PostMessageW(Window.getCurrentWindow(), new UINT(WinUser.WM_CLOSE), null, null).booleanValue();
        long timeout = System.currentTimeMillis() + 2000;
        while (!called.get() && System.currentTimeMillis() < timeout) Thread.onSpinWait();
        assertTrue(called.get(), "Custom Wndproc was not called");
    }

    @Test
    void testRichEditEnabled() {
        createTestWindow(true);
        assertNotNull(Window.getCurrentWindow());
        assertNotEquals(0, Window.getCurrentWindow().segment.address());
        assertNotEquals(0, Kernel32.INSTANCE.GetModuleHandleW(new LPCWSTR("msftedit.dll")).segment.address());
        assertNotNull(Kernel32.INSTANCE.GetModuleHandleW(new LPCWSTR("msftedit.dll")));
    }

    @Test
    void testRichEditDisabled() {
        createTestWindow(false);
        assertNotNull(Window.getCurrentWindow());
        assertNotEquals(0, Window.getCurrentWindow().segment.address());
        assertTrue(Kernel32.INSTANCE.GetModuleHandleW(new LPCWSTR("msftedit.dll")).isNull());
    }

    @Test
    void testRichEditAlreadyLoaded() {
        createTestWindow(true);
        long firstHandle = Kernel32.INSTANCE.GetModuleHandleW(new LPCWSTR("msftedit.dll")).segment.address();
        Window.createWindow(WinUser.Wndproc.defaultWndProc(), "Test1", 800, 600, true);
        assertNotNull(Window.getCurrentWindow());
        assertNotEquals(0, Window.getCurrentWindow().segment.address());
        long secondHandle = Kernel32.INSTANCE.GetModuleHandleW(new LPCWSTR("msftedit.dll")).segment.address();
        assertEquals(firstHandle, secondHandle);
    }

    @Test
    void testRichEditFailedToLoad() throws IOException {
        Files.writeString(tempDir.resolve("msftedit.dll"), "not a real dll");
        assertTrue(Kernel32.INSTANCE.SetDllDirectoryW(new LPCWSTR(tempDir.toString())).booleanValue());
        try {
            Win32Exception exception = assertThrows(Win32Exception.class, () -> Window.createWindow(WinUser.Wndproc.defaultWndProc(), "Test", 800, 600, true));
            assertNotEquals(0, exception.getErrorCode());
        } finally {
            Kernel32.INSTANCE.SetDllDirectoryW(null);
        }
        Window.createWindow(WinUser.Wndproc.defaultWndProc(), "Retry", 800, 600, true);
        assertFalse(Kernel32.INSTANCE.GetModuleHandleW(new LPCWSTR("msftedit.dll")).isNull());
    }

    @Test
    void testGetCurrentWindow() {
        assertNull(Window.getCurrentWindow());
        createTestWindow(false);
        assertNotNull(Window.getCurrentWindow());
        assertNotEquals(0, Window.getCurrentWindow().segment.address());
    }

    @Test
    void testStartExitsOnQuitMessage() {
        createTestWindow(false);
        assertTrue(User32.INSTANCE.PostMessageW(Window.getCurrentWindow(), new UINT(WinUser.WM_CLOSE), null, null).booleanValue());
        try {
            windowThread.join(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
        assertFalse(windowThread.isAlive());
    }
}