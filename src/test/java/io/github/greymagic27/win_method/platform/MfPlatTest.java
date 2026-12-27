package io.github.greymagic27.win_method.platform;

import io.github.greymagic27.win_method.COMLibrary;
import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.Memory;
import io.github.greymagic27.win_method.WinDef.ULONG;
import io.github.greymagic27.win_method.platform.com.IMFMediaBuffer;
import io.github.greymagic27.win_method.platform.com.IMFMediaType;
import io.github.greymagic27.win_method.platform.com.IMFSample;
import io.github.greymagic27.win_method.types.Mfapi;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MfPlatTest {

    private static final MfPlat mfplat = MfPlat.INSTANCE;
    private Memory ppObject;
    private Memory value;

    @BeforeEach
    void setUp() {
        ppObject = new Memory(8);
        value = new Memory(4);
        assertEquals(0, mfplat.MFStartup(new ULONG(Mfapi.MF_VERSION), new DWORD(0)).intValue());
    }

    @AfterEach
    void tearDown() {
        assertEquals(0, mfplat.MFShutdown().intValue());
        value.close();
        ppObject.close();
    }

    @Test
    void testMFCreateMediaType() {
        assertEquals(0, mfplat.MFCreateMediaType(ppObject).intValue());
        IMFMediaType mediaType = COMLibrary.load(IMFMediaType.class, ppObject.getPointer(0));
        value.setInt(0, -1);
        assertEquals(0, mediaType.GetCount(value).intValue());
        assertEquals(0, value.getInt(0));
        assertEquals(0, mediaType.Release().intValue());
    }

    @Test
    void testMFCreateMemoryBuffer() {
        assertEquals(0, mfplat.MFCreateMemoryBuffer(new DWORD(1024), ppObject).intValue());
        IMFMediaBuffer buffer = COMLibrary.load(IMFMediaBuffer.class, ppObject.getPointer(0));
        assertEquals(0, buffer.GetMaxLength(value).intValue());
        assertEquals(1024, value.getInt(0));
        assertEquals(0, buffer.Release().intValue());
    }

    @Test
    void testMFCreateSample() {
        assertEquals(0, mfplat.MFCreateSample(ppObject).intValue());
        IMFSample sample = COMLibrary.load(IMFSample.class, ppObject.getPointer(0));
        value.setInt(0, -1);
        assertEquals(0, sample.GetBufferCount(value).intValue());
        assertEquals(0, value.getInt(0));
        assertEquals(0, sample.Release().intValue());
    }

    @Test
    void testMFStartup() {
        assertEquals(0, mfplat.MFStartup(new ULONG(Mfapi.MF_VERSION), new DWORD(0)).intValue());
        assertEquals(0, mfplat.MFShutdown().intValue());
    }

    @Test
    void testMFShutdown() {
        assertEquals(0, mfplat.MFStartup(new ULONG(Mfapi.MF_VERSION), new DWORD(0)).intValue());
        assertEquals(0, mfplat.MFShutdown().intValue());
    }
}