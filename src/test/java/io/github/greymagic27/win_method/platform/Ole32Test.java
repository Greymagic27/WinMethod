package io.github.greymagic27.win_method.platform;

import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.WinNT.HRESULT;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Ole32Test {

    private static final Ole32 ole32 = Ole32.INSTANCE;

    @Test
    void testCoInitializeEx() {
        HRESULT result = ole32.CoInitializeEx(null, new DWORD(0));
        assertNotNull(result);
        assertTrue(result.intValue() == 0 || result.intValue() == 1);
        assertDoesNotThrow(ole32::CoUninitialize);
    }
}