package io.github.greymagic27.win_method.WinDef;

import java.lang.foreign.MemorySegment;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HGlobalTest {

    @Test
    void testMemorySegmentConstructor() {
        MemorySegment segment = MemorySegment.ofAddress(0x1234);
        HGLOBAL hglobal = new HGLOBAL(segment);
        assertEquals(segment, hglobal.segment);
        assertEquals(0x1234L, hglobal.segment.address());
    }

    @Test
    void testAddressConstructorStoresValue() {
        assertEquals(42L, new HGLOBAL(42L).segment.address());
        assertEquals(0L, new HGLOBAL(0L).segment.address());
        assertEquals(-123L, new HGLOBAL(-123L).segment.address());
    }

    @Test
    void testToStringContainsValue() {
        assertTrue(new HGLOBAL(0x777L).toString().contains("777"));
    }
}