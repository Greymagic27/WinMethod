package io.github.greymagic27.win_method.platform;

import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.Memory;
import io.github.greymagic27.win_method.Pointer;
import io.github.greymagic27.win_method.WinDef.HLOCAL;
import io.github.greymagic27.win_method.WinNT.LPCWSTR;
import io.github.greymagic27.win_method.WinNT.LPWSTR;
import io.github.greymagic27.win_method.types.DpApi;
import io.github.greymagic27.win_method.types.WinCrypt;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.nio.charset.StandardCharsets;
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

class Crypt32Test {

    private final Crypt32 crypt32 = Crypt32.INSTANCE;
    private final Kernel32 kernel32 = Kernel32.INSTANCE;
    private byte[] expected;
    private Memory inputMemory;
    private WinCrypt.DATA_BLOB input;

    private static DpApi.@NonNull CRYPTPROTECT_PROMPTSTRUCT prompt() {
        DpApi.CRYPTPROTECT_PROMPTSTRUCT prompt = new DpApi.CRYPTPROTECT_PROMPTSTRUCT();
        prompt.cbSize = new DWORD(prompt.size());
        prompt.dwPromptFlags = new DWORD(0);
        prompt.hwndApp = null;
        prompt.szPrompt = null;
        return prompt;
    }

    @BeforeEach
    void setUp() {
        expected = "Crypt32Test".getBytes(StandardCharsets.UTF_8);
        inputMemory = new Memory(expected.length);
        inputMemory.segment.copyFrom(MemorySegment.ofArray(expected));
        input = new WinCrypt.DATA_BLOB();
        input.cbData = new DWORD(expected.length);
        input.pbData = new Pointer(inputMemory.segment);
    }

    @AfterEach
    void afterEach() {
        inputMemory.close();
    }

    @Test
    void testCryptProtectData() {
        WinCrypt.DATA_BLOB output = new WinCrypt.DATA_BLOB();
        try {
            assertTrue(crypt32.CryptProtectData(input, new LPCWSTR("CryptProtectData Test"), null, null, prompt(), new DWORD(0), output).booleanValue());
            assertNotNull(output.pbData);
            assertFalse(output.pbData.isNull());
            assertTrue(output.cbData.intValue() > 0);
        } finally {
            assertTrue(kernel32.LocalFree(new HLOCAL(output.pbData.segment)).isNull());
        }
    }

    @Test
    void testCryptUnprotectData() {
        WinCrypt.DATA_BLOB encrypted = new WinCrypt.DATA_BLOB();
        WinCrypt.DATA_BLOB decrypted = new WinCrypt.DATA_BLOB();
        try (Memory descrMemory = new Memory(ValueLayout.ADDRESS.byteSize())) {
            descrMemory.segment.set(ValueLayout.ADDRESS, 0, MemorySegment.NULL);
            MemorySegment description = MemorySegment.NULL;
            try {
                assertTrue(crypt32.CryptProtectData(input, new LPCWSTR("CryptProtectData Test"), null, null, prompt(), new DWORD(0), encrypted).booleanValue());
                assertTrue(crypt32.CryptUnprotectData(encrypted, new LPWSTR(descrMemory.segment), null, null, prompt(), new DWORD(0), decrypted).booleanValue());
                assertNotNull(decrypted.pbData);
                assertFalse(decrypted.pbData.isNull());
                assertTrue(decrypted.cbData.intValue() > 0);
                byte[] actual = decrypted.pbData.segment.reinterpret(decrypted.cbData.intValue()).toArray(ValueLayout.JAVA_BYTE);
                assertArrayEquals(expected, actual);
                description = descrMemory.segment.get(ValueLayout.ADDRESS, 0);
                assertNotEquals(MemorySegment.NULL, description);
                LPWSTR descriptionString = new LPWSTR(description);
                System.out.println(descriptionString.getWideString(0));
                assertEquals("CryptProtectData Test", descriptionString.getWideString(0));
                System.out.println(descriptionString.getWideString(0));
            } finally {
                assertTrue(kernel32.LocalFree(new HLOCAL(description)).isNull());
                assertTrue(kernel32.LocalFree(new HLOCAL(decrypted.pbData.segment)).isNull());
                assertTrue(kernel32.LocalFree(new HLOCAL(encrypted.pbData.segment)).isNull());
            }
        }
    }
}