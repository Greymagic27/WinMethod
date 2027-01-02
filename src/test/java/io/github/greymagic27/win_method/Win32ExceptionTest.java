package io.github.greymagic27.win_method;

import io.github.greymagic27.win_method.WinNT.HRESULT;
import io.github.greymagic27.win_method.platform.User32;
import java.lang.reflect.Method;
import org.junit.jupiter.api.Test;

import static io.github.greymagic27.win_method.types.WinError.ERROR_ACCESS_DENIED;
import static io.github.greymagic27.win_method.types.WinError.ERROR_INVALID_WINDOW_HANDLE;
import static io.github.greymagic27.win_method.types.WinError.E_ACCESSDENIED;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class Win32ExceptionTest {

    @Test
    void testUsesLastError() {
        assertFalse(User32.INSTANCE.DestroyWindow(null).booleanValue());
        Win32Exception exception = new Win32Exception();
        assertEquals(ERROR_INVALID_WINDOW_HANDLE, exception.getErrorCode());
        assertEquals(0x80070578, exception.getHresult());
        assertEquals("Win32 error 1400 (HRESULT 0x80070578)", exception.getMessage());
    }

    @Test
    void testUsesLastErrorWithContext() {
        assertFalse(User32.INSTANCE.DestroyWindow(null).booleanValue());
        Win32Exception exception = new Win32Exception("DestroyWindow");
        assertEquals(ERROR_INVALID_WINDOW_HANDLE, exception.getErrorCode());
        assertEquals(0x80070578, exception.getHresult());
        assertEquals("DestroyWindow: Win32 error 1400 (HRESULT 0x80070578)", exception.getMessage());
    }

    @Test
    void testFromHResult() {
        Win32Exception exception = new Win32Exception(new HRESULT(E_ACCESSDENIED));
        assertEquals(ERROR_ACCESS_DENIED, exception.getErrorCode());
        assertEquals(E_ACCESSDENIED, exception.getHresult());
        assertEquals("Win32 error 5 (HRESULT 0x80070005)", exception.getMessage());
    }

    @Test
    void testFromHResultWithContext() {
        Win32Exception exception = new Win32Exception("MFStartup", new HRESULT(E_ACCESSDENIED));
        assertEquals(ERROR_ACCESS_DENIED, exception.getErrorCode());
        assertEquals(E_ACCESSDENIED, exception.getHresult());
        assertEquals("MFStartup: Win32 error 5 (HRESULT 0x80070005)", exception.getMessage());
    }

    @Test
    void testFromWin32() throws ReflectiveOperationException {
        Method fromWin32 = Win32Exception.class.getDeclaredMethod("fromWin32", int.class);
        fromWin32.setAccessible(true);
        assertEquals(E_ACCESSDENIED, fromWin32.invoke(null, 5));
        assertEquals(0, fromWin32.invoke(null, 0));
        assertEquals(E_ACCESSDENIED, fromWin32.invoke(null, E_ACCESSDENIED));
    }
}