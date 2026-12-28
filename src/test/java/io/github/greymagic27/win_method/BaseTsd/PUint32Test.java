package io.github.greymagic27.win_method.BaseTsd;

import io.github.greymagic27.win_method.Pointer;
import java.lang.foreign.MemorySegment;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PUint32Test {
    
    @Test
    void testConstructorStoresValue() {
        Pointer p = new Pointer(MemorySegment.ofAddress(42));
        assertEquals(42, new PUINT32(p).segment.address());
        Pointer zero = new Pointer(MemorySegment.ofAddress(0));
        assertEquals(0, new PUINT32(zero).segment.address());
        Pointer negative = new Pointer(MemorySegment.ofAddress(-123));
        assertEquals(-123, new PUINT32(negative).segment.address());
    }

    @Test
    void testPUINT32MemorySegmentConstructor() {
        MemorySegment segment = MemorySegment.ofAddress(0x1234);
        PUINT32 puint32 = new PUINT32(segment);
        assertEquals(segment, puint32.segment);
    }

    @Test
    void testPointerValue() {
        Pointer p = new Pointer(MemorySegment.ofAddress(7));
        assertEquals(p, new PUINT32(p));
    }

    @Test
    void testToStringContainsValue() {
        assertTrue(new PUINT32(new Pointer(MemorySegment.ofAddress(0x777))).toString().contains("777"));
    }
}