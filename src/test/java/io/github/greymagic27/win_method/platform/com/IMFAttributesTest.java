package io.github.greymagic27.win_method.platform.com;

import io.github.greymagic27.win_method.BaseTsd.PUINT32;
import io.github.greymagic27.win_method.BaseTsd.UINT32;
import io.github.greymagic27.win_method.COMLibrary;
import io.github.greymagic27.win_method.Memory;
import io.github.greymagic27.win_method.platform.MfPlat;
import io.github.greymagic27.win_method.types.GuidDef;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class IMFAttributesTest {

    private static final GuidDef.GUID KEY = new GuidDef.GUID("6B29FC40-CA47-1067-B31D-00DD010662DA");
    private static final GuidDef.GUID EXPECTED = new GuidDef.GUID("12345678-1234-5678-90AB-CDEF12345678");
    private Memory ppObject;
    private Memory value;
    private IMFAttributes type;

    @BeforeEach
    void setUp() {
        ppObject = new Memory(8);
        value = new Memory(4);
        assertEquals(0, MfPlat.INSTANCE.MFCreateMediaType(ppObject).intValue());
        type = COMLibrary.load(IMFAttributes.class, ppObject.getPointer(0));
    }

    @AfterEach
    void tearDown() {
        assertEquals(0, type.Release().intValue());
        assertEquals(0, MfPlat.INSTANCE.MFShutdown().intValue());
        value.close();
        ppObject.close();
    }

    @Test
    void testGetCount() {
        assertEquals(0, type.GetCount(new PUINT32(value)).intValue());
        assertEquals(0, value.getInt(0));
    }

    @Test
    void testSetGUID() {
        assertEquals(0, type.SetGUID(KEY, EXPECTED).intValue());
    }

    @Test
    void testGetGUID() {
        assertEquals(0, type.SetGUID(KEY, EXPECTED).intValue());
        try (Memory result = new Memory(16)) {
            assertEquals(0, type.GetGUID(KEY, result).intValue());
            GuidDef.GUID actual = new GuidDef.GUID();
            actual.useMemory(result.segment);
            actual.read();
            assertEquals(EXPECTED.Data1, actual.Data1);
            assertEquals(EXPECTED.Data2, actual.Data2);
            assertEquals(EXPECTED.Data3, actual.Data3);
            assertArrayEquals(EXPECTED.Data4, actual.Data4);
        }
    }

    @Test
    void testSetUINT32() {
        assertEquals(0, type.SetUINT32(KEY, new UINT32(42)).intValue());
    }

    @Test
    void testGetUINT32() {
        assertEquals(0, type.SetUINT32(KEY, new UINT32(42)).intValue());
        assertEquals(0, type.GetUINT32(KEY, new PUINT32(value)).intValue());
        assertEquals(42, value.getInt(0));
    }
}