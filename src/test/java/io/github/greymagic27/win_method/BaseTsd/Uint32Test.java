package io.github.greymagic27.win_method.BaseTsd;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Uint32Test {

    @Test
    void testConstructorStoresValue() {
        assertEquals(42, new UINT32(42).intValue());
        assertEquals(0, new UINT32(0).intValue());
        assertEquals(-123, new UINT32(-123).intValue());
    }

    @Test
    void testMinimumUnsignedValue() {
        assertEquals(0, new UINT32(0).intValue());
    }

    @Test
    void testMaximumUnsignedValue() {
        assertEquals(-1, new UINT32(-1).intValue());
    }

    @Test
    void testToStringContainsValue() {
        assertTrue(new UINT32(777).toString().contains("777"));
    }

    @Test
    void testToStringMinimumUnsignedValue() {
        assertEquals("0", new UINT32(0).toString());
    }

    @Test
    void testToStringMaximumUnsignedValue() {
        assertEquals("4294967295", new UINT32(-1).toString());
    }
}