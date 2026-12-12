package io.github.greymagic27.win_method.ShellApi;

import io.github.greymagic27.win_method.WinNT.HANDLE;
import java.lang.foreign.MemorySegment;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HDropTest {

    @Test
    void testConstructorStoresValue() {
        HANDLE p = new HANDLE(MemorySegment.ofAddress(42));
        assertEquals(42, new HDROP(p.segment).segment.address());
        HANDLE zero = new HANDLE(MemorySegment.ofAddress(0));
        assertEquals(0, new HDROP(zero.segment).segment.address());
        HANDLE negative = new HANDLE(MemorySegment.ofAddress(-123));
        assertEquals(-123, new HDROP(negative.segment).segment.address());
    }

    @Test
    void testHDROPMemorySegmentConstructor() {
        MemorySegment segment = MemorySegment.ofAddress(0x1234);
        HDROP hdrop = new HDROP(segment);
        assertEquals(segment, hdrop.segment);
    }

    @Test
    void testToStringContainsValue() {
        assertTrue(new HDROP(0x777).toString().contains("777"));
    }
}