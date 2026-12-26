package io.github.greymagic27.win_method.types;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GuidDefTest {

    private byte[] data4;

    @BeforeEach
    void setUp() {
        data4 = new byte[]{(byte) 0xB3, 0x1D, 0x00, (byte) 0xDD, 0x01, 0x06, 0x62, (byte) 0xDA};
    }

    @Test
    void testGuidStructure() {
        GuidDef.GUID guid = new GuidDef.GUID();
        guid.Data1 = 0x6B29FC40;
        guid.Data2 = (short) 0xCA47;
        guid.Data3 = (short) 0x1067;
        guid.Data4 = data4;
        assertNotNull(guid.Data4);
        assertEquals(0x6B29FC40, guid.Data1);
        assertEquals(0xCA47, Short.toUnsignedInt(guid.Data2));
        assertEquals(0x1067, Short.toUnsignedInt(guid.Data3));
        assertArrayEquals(data4, guid.Data4);
    }

    @Test
    void testGuidConstructor() {
        GuidDef.GUID guid = new GuidDef.GUID("6B29FC40-CA47-1067-B31D-00DD010662DA");
        assertEquals(0x6B29FC40, guid.Data1);
        assertEquals(0xCA47, Short.toUnsignedInt(guid.Data2));
        assertEquals(0x1067, Short.toUnsignedInt(guid.Data3));
        assertArrayEquals(data4, guid.Data4);
    }

    @Test
    void testInvalidGuid() {
        assertThrows(IllegalArgumentException.class, () -> new GuidDef.GUID("INVALID"));
    }
}