package io.github.greymagic27.win_method.platform.com;

import io.github.greymagic27.win_method.COMLibrary;
import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.Memory;
import io.github.greymagic27.win_method.WinDef.ULONG;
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

    @BeforeEach
    void setUp() {
        ppObject = new Memory(8);
        value = new Memory(4);
    }

    @AfterEach
    void tearDown() {
        value.close();
        ppObject.close();
    }

    @Test
    void testGetBufferCount() {
        assertEquals(0, mfplat.MFStartup(new ULONG(Mfapi.MF_VERSION), new DWORD(0)).intValue());
        assertEquals(0, mfplat.MFCreateSample(ppObject).intValue());
        IMFSample sample = COMLibrary.load(IMFSample.class, ppObject.getPointer(0));
        value.setInt(0, -1);
        assertEquals(0, sample.GetBufferCount(value).intValue());
        assertEquals(0, value.getInt(0));
        assertEquals(0, mfplat.MFShutdown().intValue());
    }
}