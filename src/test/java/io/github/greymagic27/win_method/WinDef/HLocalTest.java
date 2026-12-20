package io.github.greymagic27.win_method.WinDef;

import java.lang.foreign.MemorySegment;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HLocalTest {

    @Test
    void testMemorySegmentConstructor() {
        MemorySegment segment = MemorySegment.ofAddress(0x1234);
        HLOCAL hlocal = new HLOCAL(segment);
        assertEquals(segment, hlocal.segment);
        assertEquals(0x1234L, hlocal.segment.address());
    }

    @Test
    void testAddressConstructorStoresValue() {
        assertEquals(42L, new HLOCAL(42L).segment.address());
        assertEquals(0L, new HLOCAL(0L).segment.address());
        assertEquals(-123L, new HLOCAL(-123L).segment.address());
    }

    @Test
    void testToStringContainsValue() {
        assertTrue(new HLOCAL(0x777L).toString().contains("777"));
    }
}