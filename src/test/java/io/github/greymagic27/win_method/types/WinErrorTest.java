package io.github.greymagic27.win_method.types;

import org.junit.jupiter.api.Test;

import static io.github.greymagic27.win_method.types.WinError.ERROR_ACCESS_DENIED;
import static io.github.greymagic27.win_method.types.WinError.ERROR_INVALID_WINDOW_HANDLE;
import static io.github.greymagic27.win_method.types.WinError.E_ACCESSDENIED;
import static io.github.greymagic27.win_method.types.WinError.FACILITY_WIN32;
import static org.junit.jupiter.api.Assertions.assertEquals;

class WinErrorTest {

    @Test
    void testValues() {
        assertEquals(7, FACILITY_WIN32);
        assertEquals(0x80070005, E_ACCESSDENIED);
        assertEquals(5, ERROR_ACCESS_DENIED);
        assertEquals(1400, ERROR_INVALID_WINDOW_HANDLE);
    }
}