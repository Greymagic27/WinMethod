package io.github.greymagic27.win_method.WinDef;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ULongTest {

    @Test
    void testConstructorStoresValue() {
        assertEquals(42, new ULONG(42).intValue());
        assertEquals(0, new ULONG(0).intValue());
        assertEquals(-123, new ULONG(-123).intValue());
    }

    @Test
    void testMaximumUnsignedValue() {
        assertEquals(429496729, new ULONG(429496729).intValue());
    }

    @Test
    void testToStringContainsValue() {
        assertTrue(new ULONG(777).toString().contains("777"));
    }

    @Test
    void testToStringMaximumUnsignedValue() {
        assertEquals("4294967295", new ULONG(-1).toString());
    }
}