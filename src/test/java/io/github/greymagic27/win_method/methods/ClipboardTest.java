package io.github.greymagic27.win_method.methods;

import io.github.greymagic27.win_method.WinDef.HWND;
import io.github.greymagic27.win_method.WinDef.UINT;
import io.github.greymagic27.win_method.WinNT.LPCWSTR;
import io.github.greymagic27.win_method.platform.User32;
import java.util.Arrays;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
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
        assertTrue(Clipboard.setData(window, format, data));
        byte[] result = Clipboard.getData(window, format).orElseThrow();
        assertArrayEquals(data, Arrays.copyOf(result, data.length));
    }

    @Test
    void testSetDataFails() {
        HWND destroyed = CreateWindow.createStaticWindow(null, null, 0, 1, 1, 800, 600);
        user32.DestroyWindow(destroyed);
        assertFalse(Clipboard.setData(destroyed, format, new byte[]{1, 2}));
        assertFalse(Clipboard.setData(window, format, new byte[0]));
    }

    @Test
    void testGetData() {
        assertTrue(user32.OpenClipboard(window).booleanValue());
        assertTrue(user32.EmptyClipboard().booleanValue());
        assertTrue(user32.CloseClipboard().booleanValue());
        assertTrue(Clipboard.getData(window, format).isEmpty());
        byte[] data = {5, 6, 7, 8, 9, 10};
        assertTrue(Clipboard.setData(window, format, data));
        byte[] result = Clipboard.getData(window, format).orElseThrow();
        assertArrayEquals(data, Arrays.copyOf(result, data.length));
    }

    @Test
    void testGetDataFails() {
        HWND destroyed = CreateWindow.createStaticWindow(null, null, 0, 1, 1, 800, 600);
        user32.DestroyWindow(destroyed);
        assertTrue(Clipboard.getData(destroyed, format).isEmpty());
    }
}