package io.github.greymagic27.win_method.platform.com;

import io.github.greymagic27.win_method.COMLibrary;
import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.Memory;
import io.github.greymagic27.win_method.WinDef.LPDWORD;
import io.github.greymagic27.win_method.WinDef.ULONG;
import io.github.greymagic27.win_method.platform.MfPlat;
import io.github.greymagic27.win_method.types.Mfapi;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class IMFMediaBufferTest {

    private static final MfPlat mfplat = MfPlat.INSTANCE;
    private Memory ppObject;
    private Memory value;
    private IMFMediaBuffer buffer;

    @BeforeEach
    void setUp() {
        ppObject = new Memory(8);
        value = new Memory(4);
        assertEquals(0, mfplat.MFStartup(new ULONG(Mfapi.MF_VERSION), new DWORD(0)).intValue());
        assertEquals(0, mfplat.MFCreateMemoryBuffer(new DWORD(1024), ppObject).intValue());
        buffer = COMLibrary.load(IMFMediaBuffer.class, ppObject.getPointer(0));
    }

    @AfterEach
    void tearDown() {
        assertEquals(0, buffer.Release().intValue());
        assertEquals(0, mfplat.MFShutdown().intValue());
        value.close();
        ppObject.close();
    }

    @Test
    void testGetMaxLength() {
        assertEquals(0, buffer.GetMaxLength(new LPDWORD(value)).intValue());
        assertEquals(1024, value.getInt(0));
    }

    @Test
    void testLock() {
        try (Memory currentLength = new Memory(4)) {
            assertEquals(0, buffer.Lock(ppObject, new LPDWORD(value), new LPDWORD(currentLength)).intValue());
            assertFalse(ppObject.getPointer(0).isNull());
            assertEquals(1024, value.getInt(0));
            assertEquals(0, currentLength.getInt(0));
            assertEquals(0, buffer.Unlock().intValue());
        }
    }

    @Test
    void testUnlock() {
        assertEquals(0, buffer.Lock(ppObject, null, null).intValue());
        assertEquals(0, buffer.Unlock().intValue());
    }

    @Test
    void testSetCurrentLength() {
        assertEquals(0, buffer.SetCurrentLength(new DWORD(512)).intValue());
    }

    @Test
    void testGetCurrentLength() {
        assertEquals(0, buffer.SetCurrentLength(new DWORD(512)).intValue());
        assertEquals(0, buffer.GetCurrentLength(new LPDWORD(value)).intValue());
        assertEquals(512, value.getInt(0));
    }
}