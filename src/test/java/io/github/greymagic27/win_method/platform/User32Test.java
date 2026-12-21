package io.github.greymagic27.win_method.platform;

import io.github.greymagic27.win_method.BaseTsd.SIZE_T;
import io.github.greymagic27.win_method.BaseTsd.UINT_PTR;
import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.Memory;
import io.github.greymagic27.win_method.WinDef.ATOM;
import io.github.greymagic27.win_method.WinDef.BOOL;
import io.github.greymagic27.win_method.WinDef.HBRUSH;
import io.github.greymagic27.win_method.WinDef.HDC;
import io.github.greymagic27.win_method.WinDef.HGLOBAL;
import io.github.greymagic27.win_method.WinDef.HINSTANCE;
import io.github.greymagic27.win_method.WinDef.HMENU;
import io.github.greymagic27.win_method.WinDef.HWND;
import io.github.greymagic27.win_method.WinDef.LPARAM;
import io.github.greymagic27.win_method.WinDef.LPVOID;
import io.github.greymagic27.win_method.WinDef.LRESULT;
import io.github.greymagic27.win_method.WinDef.UINT;
import io.github.greymagic27.win_method.WinDef.WPARAM;
import io.github.greymagic27.win_method.WinNT.HANDLE;
import io.github.greymagic27.win_method.WinNT.LONG;
import io.github.greymagic27.win_method.WinNT.LPCWSTR;
import io.github.greymagic27.win_method.WinNT.LPWSTR;
import io.github.greymagic27.win_method.WinNT.SHORT;
import io.github.greymagic27.win_method.methods.CreateWindow;
import io.github.greymagic27.win_method.methods.Menu;
import io.github.greymagic27.win_method.types.WinBase;
import io.github.greymagic27.win_method.types.WinDef;
import io.github.greymagic27.win_method.types.WinGdi;
import io.github.greymagic27.win_method.types.WinUser;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class User32Test {
    private static final User32 user32 = User32.INSTANCE;
    private HWND window;
    private HDC hdc;
    private HMENU menu;
    private HMENU popupMenu;
    private WinUser.MSG msg;
    private WinDef.RECT rect;

    @BeforeEach
    void setUp() {
        window = CreateWindow.createStaticWindow(null, null, 0, 1, 1, 800, 600);
        hdc = user32.GetDC(window);
        menu = user32.CreateMenu();
        popupMenu = user32.CreatePopupMenu();
        msg = new WinUser.MSG();
        rect = new WinDef.RECT();
    }

    @AfterEach
    void tearDown() {
        user32.ReleaseDC(window, hdc);
        user32.DestroyWindow(window);
        user32.DestroyMenu(menu);
        user32.DestroyMenu(popupMenu);
    }

    @Test
    void testRegisterClassEx() {
        WinUser.WNDCLASSEXW wndClass = new WinUser.WNDCLASSEXW();
        wndClass.cbSize = new UINT(wndClass.size());
        wndClass.lpfnWndProc = user32::DefWindowProcW;
        wndClass.hInstance = new HINSTANCE(MemorySegment.NULL);
        wndClass.lpszClassName = new LPCWSTR("Test");
        ATOM atom = user32.RegisterClassExW(wndClass);
        assertNotNull(atom);
        assertNotEquals(0, atom.shortValue());
    }

    @Test
    void testShowWindow() {
        BOOL result = user32.ShowWindow(window, WinUser.SW_HIDE);
        assertNotNull(result);
    }

    @Test
    void testSetWindowPos() {
        BOOL result = user32.SetWindowPos(window, null, 200, 300, 400, 300, new UINT(WinUser.SWP_NOZORDER));
        assertTrue(result.booleanValue());
    }

    @Test
    void testUpdateWindow() {
        BOOL result = user32.UpdateWindow(window);
        assertTrue(result.booleanValue());
    }

    @Test
    void testDestroyWindow() {
        HWND hwnd1 = CreateWindow.createStaticWindow(null, null, 0, 0, 0, 800, 600);
        BOOL result = user32.DestroyWindow(hwnd1);
        assertTrue(result.booleanValue());
    }

    @Test
    void testTranslateMessage() {
        msg.hwnd = window;
        msg.message = new UINT(0x0);
        msg.wParam = new WPARAM(0x41);
        msg.lParam = new LPARAM(0);
        BOOL result = user32.TranslateMessage(msg);
        assertNotNull(result);
    }

    @Test
    void testDispatchMessage() {
        msg.hwnd = window;
        msg.message = new UINT(0x1);
        msg.wParam = new WPARAM(0);
        msg.lParam = new LPARAM(0);
        BOOL lresult = user32.DispatchMessageW(msg);
        assertNotNull(lresult);
    }

    @Test
    void testGetMessage() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicBoolean get = new AtomicBoolean(false);
        Thread t = new Thread(() -> {
            user32.PostQuitMessage(0);
            user32.GetMessageW(msg, null, new UINT(0), new UINT(0));
            get.set(true);
            latch.countDown();
        });
        t.start();
        assertTrue(latch.await(2, TimeUnit.SECONDS));
        assertTrue(get.get());
    }

    @Test
    void testGetWindowRect() {
        BOOL result = user32.GetWindowRect(window, rect);
        assertTrue(result.booleanValue());
        assertTrue(rect.right.intValue() > rect.left.intValue());
        assertTrue(rect.bottom.intValue() > rect.top.intValue());
    }


    @Test
    void testInvalidateRect() {
        rect.left = new LONG(0);
        rect.top = new LONG(0);
        rect.right = new LONG(100);
        rect.bottom = new LONG(100);
        BOOL result = user32.InvalidateRect(window, rect, new BOOL(0));
        assertTrue(result.booleanValue());
    }

    @Test
    void testGetClientRect() {
        BOOL result = user32.GetClientRect(window, rect);
        assertTrue(result.booleanValue());
        assertEquals(0, rect.left.intValue());
        assertEquals(0, rect.top.intValue());
        assertTrue(rect.right.intValue() > 0);
        assertTrue(rect.bottom.intValue() > 0);
        WinDef.RECT windowRect = new WinDef.RECT();
        assertTrue(user32.GetWindowRect(window, windowRect).booleanValue());
        assertTrue(rect.right.intValue() <= (windowRect.right.intValue() - windowRect.left.intValue()));
        assertTrue(rect.bottom.intValue() <= (windowRect.bottom.intValue() - windowRect.top.intValue()));
    }

    @Test
    void testFillRect() {
        assertNotNull(hdc);
        rect.left = new LONG(0);
        rect.top = new LONG(0);
        rect.right = new LONG(100);
        rect.bottom = new LONG(100);
        HBRUSH hbrush = new HBRUSH(GDI32.INSTANCE.GetStockObject(WinGdi.WHITE_BRUSH));
        assertNotNull(hbrush);
        int result = user32.FillRect(hdc, rect, hbrush);
        assertNotEquals(0, result);
        user32.ReleaseDC(window, hdc);
    }

    @Test
    void testGetSystemMetrics() {
        int width = user32.GetSystemMetrics(WinUser.SM_CXSCREEN);
        int height = user32.GetSystemMetrics(WinUser.SM_CYSCREEN);
        assertTrue(width > 0);
        assertTrue(height > 0);
    }

    @Test
    void testDefWindowProc() {
        WPARAM wparam = new WPARAM(0);
        LPARAM lparam = new LPARAM(0);
        LRESULT result = user32.DefWindowProcW(window, new UINT(0x000F), wparam, lparam);
        assertNotNull(result);
    }

    @Test
    void testCreateWindowEx() {
        assertNotNull(window);
        assertNotEquals(0, window.segment.address());
    }

    @Test
    void testPostQuitMessage() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicBoolean quit = new AtomicBoolean(false);
        Thread t = new Thread(() -> {
            user32.PostQuitMessage(0);
            BOOL result = user32.GetMessageW(msg, null, new UINT(0), new UINT(0));
            if (!result.booleanValue()) quit.set(true);
            latch.countDown();
        });
        t.start();
        assertTrue(latch.await(2, TimeUnit.SECONDS));
        assertTrue(quit.get());
    }

    @Test
    void testPostMessage() throws InterruptedException {
        CountDownLatch ready = new CountDownLatch(1);
        AtomicBoolean received = new AtomicBoolean(false);
        int testMessage = WinUser.WM_COMMAND;
        Thread window = new Thread(() -> {
            WinUser.WNDCLASSEXW wc = new WinUser.WNDCLASSEXW();
            wc.cbSize = new UINT(wc.size());
            wc.lpfnWndProc = (hWnd, uMsg, wParam, lParam) -> {
                if (uMsg.intValue() == testMessage) {
                    received.set(true);
                    return new LRESULT(0);
                }
                return user32.DefWindowProcW(hWnd, uMsg, wParam, lParam);
            };
            wc.hInstance = new HINSTANCE(MemorySegment.NULL);
            wc.lpszClassName = new LPCWSTR("PostMessageTestClass");
            user32.RegisterClassExW(wc);
            this.window = user32.CreateWindowExW(new DWORD(0), wc.lpszClassName, new LPCWSTR("PostMessageTest"), new DWORD(WinUser.WS_OVERLAPPED), 0, 0, 100, 100, null, null, null, null);
            ready.countDown();
            WinUser.MSG msg = new WinUser.MSG();
            while (user32.GetMessageW(msg, null, new UINT(0), new UINT(0)).booleanValue()) {
                user32.TranslateMessage(msg);
                user32.DispatchMessageW(msg);
            }
        });
        window.start();
        assertTrue(ready.await(2, TimeUnit.SECONDS));
        BOOL result = user32.PostMessageW(this.window, new UINT(testMessage), new WPARAM(0), new LPARAM(0));
        assertTrue(result.booleanValue());
        long timeout = System.currentTimeMillis() + 2000;
        while (!received.get() && System.currentTimeMillis() < timeout) {
            Thread.onSpinWait();
        }
        assertTrue(received.get(), "Message was not received");
        user32.PostQuitMessage(0);
    }

    @Test
    void testMoveWindow() {
        BOOL result = user32.MoveWindow(window, 200, 300, 400, 300, new BOOL(1));
        assertTrue(result.booleanValue());
        BOOL getRectResult = user32.GetWindowRect(window, rect);
        assertTrue(getRectResult.booleanValue());
        assertTrue(rect.right.intValue() - rect.left.intValue() >= 400);
        assertTrue(rect.bottom.intValue() - rect.top.intValue() >= 300);
    }

    @Test
    void testAppendMenu() {
        assertNotNull(menu);
        assertNotEquals(0, menu.segment.address());
        BOOL result = user32.AppendMenuW(menu, new UINT(WinUser.MF_STRING), new UINT_PTR(1001), new LPCWSTR("Test Item"));
        assertTrue(result.booleanValue());
        user32.DestroyMenu(menu);
    }

    @Test
    void testAppendPopupMenu() {
        assertNotNull(menu);
        assertNotNull(popupMenu);
        BOOL result = user32.AppendMenuW(menu, new UINT(WinUser.MF_POPUP), new UINT_PTR(popupMenu.segment.address()), new LPCWSTR("Test"));
        assertTrue(result.booleanValue());
        user32.DestroyMenu(popupMenu);
        user32.DestroyMenu(menu);
    }

    @Test
    void testSetMenu() {
        BOOL result = user32.SetMenu(window, menu);
        assertTrue(result.booleanValue());
        user32.DestroyMenu(menu);
    }

    @Test
    void testDestroyMenu() {
        assertNotNull(menu);
        assertNotEquals(0, menu.segment.address());
        BOOL result = user32.DestroyMenu(menu);
        assertTrue(result.booleanValue());
    }

    @Test
    void testGetKeyState() {
        SHORT result = user32.GetKeyState(WinUser.VK_SHIFT);
        assertNotNull(result);
    }

    @Test
    void testMessageBox() {
        int result = user32.MessageBoxW(window, new LPCWSTR("Test"), new LPCWSTR("Test"), new UINT(WinUser.MB_OK));
        assertEquals(WinUser.IDOK, result);
    }

    @Test
    void testSetWindowText() {
        assertNotNull(window);
        assertNotEquals(0, window.segment.address());
        BOOL result = user32.SetWindowTextW(window, new LPCWSTR("New Window Title"));
        assertNotNull(result);
        assertTrue(result.booleanValue());
    }

    @Test
    void testBeginPaint() {
        assertTrue(user32.InvalidateRect(window, null, new BOOL(1)).booleanValue());
        assertTrue(user32.UpdateWindow(window).booleanValue());
        WinUser.PAINTSTRUCT paintstruct = new WinUser.PAINTSTRUCT();
        HDC hdc = user32.BeginPaint(window, paintstruct);
        assertNotNull(hdc);
        assertNotEquals(0, hdc.segment.address());
        assertNotNull(paintstruct.hdc);
        assertEquals(hdc.segment.address(), paintstruct.hdc.segment.address());
        assertTrue(user32.EndPaint(window, paintstruct).booleanValue());
    }

    @Test
    void testEndPaint() {
        WinUser.PAINTSTRUCT paintstruct = new WinUser.PAINTSTRUCT();
        assertNotNull(user32.BeginPaint(window, paintstruct));
        assertNotEquals(0, paintstruct.hdc.segment.address());
        BOOL result = user32.EndPaint(window, paintstruct);
        assertNotNull(result);
        assertTrue(result.booleanValue());
    }

    @Test
    void testDrawMenuBar() {
        assertNotNull(menu);
        assertNotEquals(0, menu.segment.address());
        BOOL appendResult = user32.AppendMenuW(menu, new UINT(WinUser.MF_STRING), new UINT_PTR(1001), new LPCWSTR("Test Item"));
        assertTrue(appendResult.booleanValue());
        BOOL setMenuResult = user32.SetMenu(window, menu);
        assertTrue(setMenuResult.booleanValue());
        BOOL drawResult = user32.DrawMenuBar(window);
        assertNotNull(drawResult);
        assertTrue(drawResult.booleanValue());
        user32.DestroyMenu(menu);
    }

    @Test
    void testGetDC() {
        assertNotNull(hdc);
        assertNotEquals(0, hdc.segment.address());
    }

    @Test
    void testReleaseDC() {
        assertNotNull(hdc);
        assertNotEquals(0, hdc.segment.address());
        int result = user32.ReleaseDC(window, hdc);
        assertEquals(1, result);
    }

    @Test
    void testGetParent() {
        HWND child = user32.CreateWindowExW(new DWORD(0), new LPCWSTR("STATIC"), new LPCWSTR("Child"), new DWORD(WinUser.WS_CHILD | WinUser.WS_VISIBLE), 0, 0, 100, 100, window, new HMENU(MemorySegment.ofAddress(0)), null, null);
        assertNotNull(child);
        assertNotEquals(0, child.segment.address());
        HWND parent = user32.GetParent(child);
        assertNotNull(parent);
        assertEquals(window.segment.address(), parent.segment.address());
        user32.DestroyWindow(child);
    }

    @Test
    void testSendMessage() {
        int testMessage = WinUser.WM_COMMAND;
        long expected = 12345;
        WinUser.WNDCLASSEXW wc = new WinUser.WNDCLASSEXW();
        wc.lpszClassName = new LPCWSTR("ClassName");
        wc.cbSize = new UINT(wc.size());
        wc.lpfnWndProc = (hWnd, uMsg, wParam, lParam) -> {
            if (uMsg.intValue() == testMessage) return new LRESULT(expected);
            return User32.INSTANCE.DefWindowProcW(hWnd, uMsg, wParam, lParam);
        };
        ATOM atom = user32.RegisterClassExW(wc);
        assertNotNull(atom);
        assertNotEquals(0, atom.shortValue());
        HWND testWindow = user32.CreateWindowExW(new DWORD(0), wc.lpszClassName, new LPCWSTR("SendMessageTest"), new DWORD(WinUser.WS_OVERLAPPED), 0, 0, 100, 100, null, null, null, null);
        assertNotNull(testWindow);
        assertNotEquals(0, testWindow.segment.address());
        LRESULT result = user32.SendMessageW(testWindow, new UINT(testMessage), new WPARAM(0), new LPARAM(0));
        assertNotNull(result);
        assertEquals(expected, result.longValue());
    }

    @Test
    void testGetWindowText() {
        assertNotNull(window);
        assertNotEquals(0, window.segment.address());
        String title = "Title";
        BOOL setResult = user32.SetWindowTextW(window, new LPCWSTR(title));
        assertTrue(setResult.booleanValue());
        int length = user32.GetWindowTextLengthW(window);
        assertEquals(title.length(), length);
        int buffer = length + 1;
        try (Memory memory = new Memory(buffer * 2L)) {
            LPWSTR lpString = new LPWSTR(memory.segment);
            int copied = user32.GetWindowTextW(window, lpString, buffer);
            assertEquals(title.length(), copied);
            assertEquals(title, memory.getWideString(0));
        }
    }

    @Test
    void testGetWindowTextLength() {
        assertNotNull(window);
        assertNotEquals(0, window.segment.address());
        String title = "Title";
        BOOL setResult = user32.SetWindowTextW(window, new LPCWSTR(title));
        assertTrue(setResult.booleanValue());
        int length = user32.GetWindowTextLengthW(window);
        assertEquals(title.length(), length);
    }

    @Test
    void testEnableWindow() {
        user32.EnableWindow(window, new BOOL(1));
        BOOL result = user32.EnableWindow(window, new BOOL(0));
        assertNotNull(result);
        assertFalse(result.booleanValue());
        result = user32.EnableWindow(window, new BOOL(1));
        assertNotNull(result);
        assertTrue(result.booleanValue());
        result = user32.EnableWindow(window, new BOOL(0));
        assertNotNull(result);
        assertFalse(result.booleanValue());
    }

    @Test
    void testGetWindowLongPtr() {
        int expectedStyle = WinUser.WS_CHILD | WinUser.WS_VISIBLE;
        HWND testWindow = user32.CreateWindowExW(new DWORD(0), new LPCWSTR("STATIC"), new LPCWSTR("Test"), new DWORD(expectedStyle), 0, 0, 100, 100, window, null, null, null);
        assertNotNull(testWindow);
        assertNotEquals(0, testWindow.segment.address());
        long actualStyle = user32.GetWindowLongPtrW(testWindow, WinUser.GWL_STYLE).longValue();
        assertEquals(expectedStyle, actualStyle & 0xFFFFFFFFL);
        user32.DestroyWindow(testWindow);
    }

    @Test
    void testLoadImage() {
        HANDLE image = user32.LoadImageW(null, new LPCWSTR(MemorySegment.ofAddress(WinUser.MAKEINTRESOURCEW(32512).segment.address())), new UINT(WinUser.IMAGE_ICON), 0, 0, new UINT(WinUser.LR_SHARED));
        assertNotNull(image);
        assertNotEquals(0, image.segment.address());
    }

    @Test
    void testTrackPopupMenu() throws InterruptedException {
        assertNotNull(popupMenu);
        assertNotEquals(0, popupMenu.segment.address());
        try {
            boolean appendResult = Menu.appendString(menu, 1001, "Test Item");
            assertTrue(appendResult);
            CountDownLatch started = new CountDownLatch(1);
            AtomicBoolean completed = new AtomicBoolean(false);
            Thread tracker = new Thread(() -> {
                started.countDown();
                user32.TrackPopupMenu(popupMenu, new UINT(WinUser.TPM_NONOTIFY), 0, 0, 0, window, null);
                completed.set(true);
            });
            tracker.start();
            assertTrue(started.await(2, TimeUnit.SECONDS));
            Thread.sleep(100);
            user32.PostMessageW(window, new UINT(WinUser.WM_CANCELMODE), new WPARAM(0), new LPARAM(0));
            tracker.join(2000);
            assertTrue(completed.get());
        } finally {
            user32.DestroyMenu(popupMenu);
        }
    }

    @Test
    void testSetFocus() {
        HWND first = CreateWindow.createEditWindow("First", window, 1, 0, 0, 100, 25, false);
        HWND second = CreateWindow.createEditWindow("Second", window, 2, 0, 30, 100, 25, false);
        try {
            assertNotNull(first);
            assertNotNull(second);
            assertNotEquals(0, first.segment.address());
            assertNotEquals(0, second.segment.address());
            user32.SetFocus(first);
            HWND previous = user32.SetFocus(second);
            assertNotNull(previous);
            assertEquals(first.segment.address(), previous.segment.address());
            previous = user32.SetFocus(first);
            assertNotNull(previous);
            assertEquals(second.segment.address(), previous.segment.address());
        } finally {
            user32.DestroyWindow(first);
            user32.DestroyWindow(second);
        }
    }

    @Test
    void testFindWindow() {
        String title = "FindWindowTest";
        HWND testWindow = CreateWindow.createStaticWindow(title, null, 0, 0, 0, 0, 0);
        assertNotNull(testWindow);
        assertNotEquals(0, testWindow.segment.address());
        try {
            HWND found = user32.FindWindowW(new LPCWSTR("STATIC"), new LPCWSTR(title));
            assertNotNull(found);
            assertNotEquals(0, found.segment.address());
            assertEquals(testWindow.segment.address(), found.segment.address());
        } finally {
            user32.DestroyWindow(testWindow);
        }
    }

    @Test
    void testSetTimer() {
        CountDownLatch latch = new CountDownLatch(1);
        AtomicLong timerId = new AtomicLong(0);
        WinUser.TIMERPROC timerproc = (_, _, idEvent, _) -> {
            timerId.set(idEvent.longValue());
            latch.countDown();
        };
        UINT_PTR id = user32.SetTimer(window, new UINT_PTR(1), new UINT(100), timerproc);
        assertNotNull(id);
        assertNotEquals(0, id.longValue());
        try {
            long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(5);
            while (latch.getCount() > 0 && System.nanoTime() < deadline) {
                if (user32.PeekMessageW(msg, window, new UINT(WinUser.WM_TIMER), new UINT(WinUser.WM_TIMER), new UINT(WinUser.PM_REMOVE)).booleanValue()) {
                    user32.DispatchMessageW(msg);
                } else {
                    Thread.onSpinWait();
                }
            }
            assertEquals(0, latch.getCount());
            assertEquals(id.longValue(), timerId.get());
        } finally {
            user32.KillTimer(window, id);
        }
    }

    @Test
    void testKillTimer() {
        UINT_PTR id = user32.SetTimer(window, new UINT_PTR(1), new UINT(60000), null);
        assertNotNull(id);
        assertNotEquals(0, id.longValue());
        assertTrue(user32.KillTimer(window, id).booleanValue());
        assertFalse(user32.KillTimer(window, id).booleanValue());
    }

    @Test
    void testPeekMessage() {
        int testMsg = WinUser.WM_USER + 1;
        assertTrue(user32.PostMessageW(window, new UINT(testMsg), new WPARAM(123), new LPARAM(456)).booleanValue());
        BOOL result = user32.PeekMessageW(msg, window, new UINT(testMsg), new UINT(testMsg), new UINT(WinUser.PM_REMOVE));
        assertTrue(result.booleanValue());
        assertEquals(testMsg, msg.message.intValue());
        assertEquals(123, msg.wParam.longValue());
        assertEquals(456, msg.lParam.longValue());
        assertFalse(user32.PeekMessageW(msg, window, new UINT(testMsg), new UINT(testMsg), new UINT(WinUser.PM_REMOVE)).booleanValue());
    }

    @Test
    void testSetCapture() {
        HWND window1 = CreateWindow.createStaticWindow(null, null, 0, 1, 1, 800, 600);
        try {
            assertNotNull(window);
            assertNotNull(window1);
            assertNotEquals(0, window.segment.address());
            assertNotEquals(0, window1.segment.address());
            HWND previous = user32.SetCapture(window);
            assertNotNull(previous);
            assertEquals(0, previous.segment.address());
            previous = user32.SetCapture(window1);
            assertNotNull(previous);
            assertEquals(window.segment.address(), previous.segment.address());
            previous = user32.SetCapture(window);
            assertNotNull(previous);
            assertEquals(window1.segment.address(), previous.segment.address());
        } finally {
            user32.ReleaseCapture();
            user32.DestroyWindow(window1);
        }
    }

    @Test
    void testReleaseCapture() {
        HWND window1 = CreateWindow.createStaticWindow(null, null, 0, 1, 1, 800, 600);
        try {
            assertNotNull(window1);
            assertNotEquals(0, window1.segment.address());
            user32.SetCapture(window);
            BOOL result = user32.ReleaseCapture();
            assertTrue(result.booleanValue());
            HWND previous = user32.SetCapture(window1);
            assertNotNull(previous);
            assertEquals(0, previous.segment.address());
        } finally {
            user32.ReleaseCapture();
            user32.DestroyWindow(window1);
        }
    }

    @Test
    void testGetMenu() {
        assertNotNull(menu);
        assertNotEquals(0, menu.segment.address());
        try {
            assertTrue(user32.AppendMenuW(menu, new UINT(WinUser.MF_STRING), new UINT_PTR(1001), new LPCWSTR("Test")).booleanValue());
            assertTrue(user32.SetMenu(window, menu).booleanValue());
            HMENU result = user32.GetMenu(window);
            assertNotNull(result);
            assertEquals(menu.segment.address(), result.segment.address());
        } finally {
            user32.SetMenu(window, null);
        }
    }

    @Test
    void testGetMenuItemCount() {
        assertNotNull(menu);
        assertNotEquals(0, menu.segment.address());
        assertEquals(0, user32.GetMenuItemCount(menu));
        assertTrue(Menu.appendString(menu, 1001, "Test"));
        assertEquals(1, user32.GetMenuItemCount(menu));
        assertTrue(Menu.appendString(menu, 1002, "Test2"));
        assertEquals(2, user32.GetMenuItemCount(menu));
    }

    @Test
    void testDeleteMenu() {
        assertNotNull(menu);
        assertNotEquals(0, menu.segment.address());
        assertTrue(Menu.appendString(menu, 1001, "Test"));
        assertTrue(Menu.appendString(menu, 1002, "Test2"));
        assertEquals(2, user32.GetMenuItemCount(menu));
        BOOL result = user32.DeleteMenu(menu, new UINT(0), new UINT(WinUser.MF_BYPOSITION));
        assertTrue(result.booleanValue());
        assertEquals(1, user32.GetMenuItemCount(menu));
        result = user32.DeleteMenu(menu, new UINT(0), new UINT(WinUser.MF_BYPOSITION));
        assertTrue(result.booleanValue());
        assertEquals(0, user32.GetMenuItemCount(menu));
    }

    @Test
    void testCheckMenuRadioItem() {
        assertTrue(Menu.appendString(menu, 1001, "Item 1"));
        assertTrue(Menu.appendString(menu, 1002, "Item 2"));
        assertTrue(Menu.appendString(menu, 1003, "Item 3"));
        BOOL result = user32.CheckMenuRadioItem(menu, new UINT(0), new UINT(2), new UINT(1), new UINT(WinUser.MF_BYPOSITION));
        assertTrue(result.booleanValue());
        assertEquals(0, user32.GetMenuState(menu, new UINT(1001), new UINT(WinUser.MF_BYCOMMAND)).intValue() & WinUser.MF_CHECKED);
        assertNotEquals(0, user32.GetMenuState(menu, new UINT(1002), new UINT(WinUser.MF_BYCOMMAND)).intValue() & WinUser.MF_CHECKED);
        assertEquals(0, user32.GetMenuState(menu, new UINT(1003), new UINT(WinUser.MF_BYCOMMAND)).intValue() & WinUser.MF_CHECKED);
    }

    @Test
    void testGetSubMenu() {
        assertTrue(Menu.appendPopupMenu(menu, new HMENU(popupMenu.segment), "Submenu"));
        HMENU result = user32.GetSubMenu(menu, 0);
        assertNotNull(result);
        assertEquals(popupMenu.segment.address(), result.segment.address());
    }

    @Test
    void testGetMenuState() {
        assertTrue(user32.AppendMenuW(menu, new UINT(WinUser.MF_STRING | WinUser.MF_CHECKED), new UINT_PTR(1001), new LPCWSTR("Checked item")).booleanValue());
        assertTrue(Menu.appendString(popupMenu, 2001, "Submenu item 1"));
        assertTrue(Menu.appendString(popupMenu, 2002, "Submenu item 2"));
        assertTrue(Menu.appendPopupMenu(menu, new HMENU(popupMenu.segment), "Submenu"));
        UINT itemState = user32.GetMenuState(menu, new UINT(1001), new UINT(WinUser.MF_BYCOMMAND));
        assertNotEquals(-1, itemState.intValue());
        assertNotEquals(0, itemState.intValue() & WinUser.MF_CHECKED);
        UINT submenuState = user32.GetMenuState(menu, new UINT(1), new UINT(WinUser.MF_BYPOSITION));
        assertNotEquals(-1, submenuState.intValue());
        assertEquals(2, (submenuState.intValue() >> 8) & 0xFF);
    }

    @Test
    void testRegisterClipboardFormat() {
        String formatName = "User32Test.Clipboard";
        UINT format = user32.RegisterClipboardFormatW(new LPCWSTR(formatName));
        assertNotNull(format);
        assertNotEquals(0, format.intValue());
        UINT registered = user32.RegisterClipboardFormatW(new LPCWSTR(formatName));
        assertNotNull(registered);
        assertNotEquals(0, registered.intValue());
        assertEquals(format.intValue(), registered.intValue());
    }

    @Test
    void testOpenClipboard() {
        BOOL result = user32.OpenClipboard(window);
        assertNotNull(result);
        assertTrue(result.booleanValue());
        assertTrue(user32.CloseClipboard().booleanValue());
    }

    @Test
    void testCloseClipboard() {
        assertTrue(user32.OpenClipboard(window).booleanValue());
        BOOL result = user32.CloseClipboard();
        assertNotNull(result);
        assertTrue(result.booleanValue());
    }

    @Test
    void testEmptyClipboard() {
        assertTrue(user32.OpenClipboard(window).booleanValue());
        BOOL result = user32.EmptyClipboard();
        assertNotNull(result);
        assertTrue(result.booleanValue());
        assertTrue(user32.CloseClipboard().booleanValue());
    }

    @Test
    void testSetClipboardData() {
        UINT format = user32.RegisterClipboardFormatW(new LPCWSTR("User32Test.SetClipboardData"));
        assertNotEquals(0, format.intValue());
        HGLOBAL global = createClipboardMemory(new byte[]{1, 2, 3, 4});
        assertTrue(user32.OpenClipboard(window).booleanValue());
        try {
            assertTrue(user32.EmptyClipboard().booleanValue());
            HANDLE result = user32.SetClipboardData(format, global);
            assertNotNull(result);
            assertNotEquals(0, result.segment.address());
            global = null;
        } finally {
            user32.CloseClipboard();
            if (global != null) Kernel32.INSTANCE.GlobalFree(global);
        }
    }

    @Test
    void testGetClipboardData() {
        UINT format = user32.RegisterClipboardFormatW(new LPCWSTR("User32Test.GetClipboardData"));
        assertNotEquals(0, format.intValue());
        byte[] expected = {1, 2, 3, 4};
        HGLOBAL global = createClipboardMemory(expected);
        assertTrue(user32.OpenClipboard(window).booleanValue());
        try {
            assertTrue(user32.EmptyClipboard().booleanValue());
            HANDLE setResult = user32.SetClipboardData(format, global);
            assertNotNull(setResult);
            assertNotEquals(0, setResult.segment.address());
            global = null;
            HANDLE result = user32.GetClipboardData(format);
            assertNotNull(result);
            assertNotEquals(0, result.segment.address());
            HGLOBAL clipboardData = new HGLOBAL(result.segment);
            LPVOID pointer = Kernel32.INSTANCE.GlobalLock(clipboardData);
            assertNotNull(pointer);
            assertNotEquals(0, pointer.segment.address());
            try {
                byte[] actual = pointer.segment.reinterpret(expected.length).toArray(ValueLayout.JAVA_BYTE);
                assertArrayEquals(expected, actual);
            } finally {
                Kernel32.INSTANCE.GlobalUnlock(clipboardData);
            }
        } finally {
            user32.CloseClipboard();
            if (global != null) Kernel32.INSTANCE.GlobalFree(global);
        }
    }

    private @NonNull HGLOBAL createClipboardMemory(byte @NonNull [] data) {
        HGLOBAL global = Kernel32.INSTANCE.GlobalAlloc(new UINT(WinBase.GMEM_MOVEABLE), new SIZE_T(data.length));
        assertNotEquals(0, global.segment.address());
        LPVOID pointer = Kernel32.INSTANCE.GlobalLock(global);
        assertNotEquals(0, pointer.segment.address());
        try {
            pointer.segment.reinterpret(data.length).copyFrom(MemorySegment.ofArray(data));
        } finally {
            Kernel32.INSTANCE.GlobalUnlock(global);
        }
        return global;
    }
}