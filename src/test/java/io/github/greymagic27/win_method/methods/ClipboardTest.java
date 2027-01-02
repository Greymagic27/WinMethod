package io.github.greymagic27.win_method.methods;

import io.github.greymagic27.win_method.BaseTsd.SIZE_T;
import io.github.greymagic27.win_method.Win32Exception;
import io.github.greymagic27.win_method.WinDef.HGLOBAL;
import io.github.greymagic27.win_method.WinDef.HWND;
import io.github.greymagic27.win_method.WinDef.UINT;
import io.github.greymagic27.win_method.WinNT.LPCWSTR;
import io.github.greymagic27.win_method.platform.Kernel32;
import io.github.greymagic27.win_method.platform.User32;
import io.github.greymagic27.win_method.types.WinBase;
import io.github.greymagic27.win_method.types.WinUser;
import java.util.Arrays;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ClipboardTest {

    private static final User32 user32 = User32.INSTANCE;
    private HWND window;
    private UINT format;

    @BeforeEach
    void setUp() {
        window = CreateWindow.createStaticWindow(null, null, 0, 1, 1, 800, 600);
        format = user32.RegisterClipboardFormatW(new LPCWSTR("ClipboardTest.Format"));
    }

    @AfterEach
    void tearDown() {
        user32.DestroyWindow(window);
    }

    @Test
    void testSetData() {
        byte[] data = {1, 2, 3, 4, 5, 6, 7, 8};
        Clipboard.setData(window, format, data);
        byte[] result = Clipboard.getData(window, format).orElseThrow();
        assertArrayEquals(data, Arrays.copyOf(result, data.length));
    }

    @Test
    void testSetDataInvalidOwner() {
        HWND destroyed = destroyedWindow();
        Win32Exception exception = assertThrows(Win32Exception.class, () -> Clipboard.setData(destroyed, format, new byte[]{1, 2}));
        assertEquals("Win32 error 1400 (HRESULT 0x80070578)", exception.getMessage());
    }

    @Test
    void testSetDataEmpty() {
        Win32Exception exception = assertThrows(Win32Exception.class, () -> Clipboard.setData(window, format, new byte[0]));
        assertEquals("Win32 error 157 (HRESULT 0x8007009D)", exception.getMessage());
    }

    @Test
    void testSetDataInvalidFormat() {
        Win32Exception exception = assertThrows(Win32Exception.class, () -> Clipboard.setData(window, new UINT(0), new byte[]{1, 2}));
        assertEquals(String.format("Win32 error %d (HRESULT 0x%08X)", exception.getErrorCode(), exception.getHresult()), exception.getMessage());
    }

    @Test
    void testGetData() {
        assertTrue(user32.OpenClipboard(window).booleanValue());
        assertTrue(user32.EmptyClipboard().booleanValue());
        assertTrue(user32.CloseClipboard().booleanValue());
        assertTrue(Clipboard.getData(window, format).isEmpty());
        byte[] data = {5, 6, 7, 8, 9, 10};
        Clipboard.setData(window, format, data);
        byte[] result = Clipboard.getData(window, format).orElseThrow();
        assertArrayEquals(data, Arrays.copyOf(result, data.length));
    }

    @Test
    void testGetDataInvalidOwner() {
        HWND destroyed = destroyedWindow();
        assertThrows(Win32Exception.class, () -> Clipboard.getData(destroyed, format));
    }

    @Test
    void testGetDataLockFails() {
        UINT privateFormat = new UINT(WinUser.CF_PRIVATEFIRST);
        HGLOBAL discarded = Kernel32.INSTANCE.GlobalAlloc(new UINT(WinBase.GMEM_MOVEABLE), new SIZE_T(0));
        try {
            assertTrue(user32.OpenClipboard(window).booleanValue());
            assertTrue(user32.EmptyClipboard().booleanValue());
            assertFalse(user32.SetClipboardData(privateFormat, discarded).isNull());
            assertTrue(user32.CloseClipboard().booleanValue());
            assertThrows(Win32Exception.class, () -> Clipboard.getData(window, privateFormat));
        } finally {
            Kernel32.INSTANCE.GlobalFree(discarded);
        }
    }

    private static HWND destroyedWindow() {
        HWND destroyed = CreateWindow.createStaticWindow(null, null, 0, 1, 1, 800, 600);
        user32.DestroyWindow(destroyed);
        return destroyed;
    }
}