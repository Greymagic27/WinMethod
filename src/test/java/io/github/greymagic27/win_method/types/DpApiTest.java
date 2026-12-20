package io.github.greymagic27.win_method.types;

import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.WinNT.LPCWSTR;
import org.junit.jupiter.api.Test;

import static io.github.greymagic27.win_method.types.DpApi.CRYPTPROTECT_UI_FORBIDDEN;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class DpApiTest {

    @Test
    void testValues() {
        assertEquals(0x1, CRYPTPROTECT_UI_FORBIDDEN);
    }

    @Test
    void testCryptProtectPromptStruct() {
        DpApi.CRYPTPROTECT_PROMPTSTRUCT structure = new DpApi.CRYPTPROTECT_PROMPTSTRUCT();
        structure.cbSize = new DWORD(structure.size());
        structure.dwPromptFlags = new DWORD(0);
        structure.hwndApp = null;
        structure.szPrompt = new LPCWSTR("Test Prompt");
        assertNotNull(structure);
        assertEquals(structure.size(), structure.cbSize.intValue());
        assertEquals(0, structure.dwPromptFlags.intValue());
        assertNull(structure.hwndApp);
        assertEquals("Test Prompt", structure.szPrompt.getWideString(0));
    }
}