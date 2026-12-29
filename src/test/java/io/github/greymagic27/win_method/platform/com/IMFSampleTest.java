package io.github.greymagic27.win_method.platform.com;

import io.github.greymagic27.win_method.COMLibrary;
import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.Memory;
import io.github.greymagic27.win_method.WinDef.LPDWORD;
import io.github.greymagic27.win_method.WinDef.ULONG;
import io.github.greymagic27.win_method.WinNT.LONGLONG;
import io.github.greymagic27.win_method.platform.MfPlat;
import io.github.greymagic27.win_method.types.Mfapi;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IMFSampleTest {

    private static final MfPlat mfplat = MfPlat.INSTANCE;
    private Memory ppObject;
    private Memory value;
    private IMFSample sample;

    @BeforeEach
    void setUp() {
        ppObject = new Memory(8);
        value = new Memory(4);
        assertEquals(0, mfplat.MFStartup(new ULONG(Mfapi.MF_VERSION), new DWORD(0)).intValue());
        assertEquals(0, mfplat.MFCreateSample(ppObject).intValue());
        sample = COMLibrary.load(IMFSample.class, ppObject.getPointer(0));
    }

    @AfterEach
    void tearDown() {
        assertEquals(0, sample.Release().intValue());
        assertEquals(0, mfplat.MFShutdown().intValue());
        value.close();
        ppObject.close();
    }

    @Test
    void testGetBufferCount() {
        assertEquals(0, sample.GetBufferCount(new LPDWORD(value)).intValue());
        assertEquals(0, value.getInt(0));
    }

    @Test
    void testAddBuffer() {
        assertEquals(0, mfplat.MFCreateMemoryBuffer(new DWORD(1024), ppObject).intValue());
        IMFMediaBuffer buffer = COMLibrary.load(IMFMediaBuffer.class, ppObject.getPointer(0));
        assertEquals(0, sample.AddBuffer(buffer).intValue());
        assertEquals(0, sample.GetBufferCount(new LPDWORD(value)).intValue());
        assertEquals(1, value.getInt(0));
        buffer.Release();
    }

    @Test
    void testConvertToContiguousBuffer() {
        assertEquals(0, mfplat.MFCreateMemoryBuffer(new DWORD(1024), ppObject).intValue());
        IMFMediaBuffer buffer = COMLibrary.load(IMFMediaBuffer.class, ppObject.getPointer(0));
        assertEquals(0, sample.AddBuffer(buffer).intValue());
        assertEquals(0, sample.ConvertToContiguousBuffer(ppObject).intValue());
        IMFMediaBuffer contiguous = COMLibrary.load(IMFMediaBuffer.class, ppObject.getPointer(0));
        assertEquals(0, contiguous.GetMaxLength(new LPDWORD(value)).intValue());
        assertEquals(1024, value.getInt(0));
        contiguous.Release();
        buffer.Release();
    }

    @Test
    void testSetSampleTime() {
        assertEquals(0, sample.SetSampleTime(new LONGLONG(10000000)).intValue());
    }

    @Test
    void testSetSampleDuration() {
        assertEquals(0, sample.SetSampleDuration(new LONGLONG(10000000)).intValue());
    }
}