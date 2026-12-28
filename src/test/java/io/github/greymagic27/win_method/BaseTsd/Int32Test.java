package io.github.greymagic27.win_method.BaseTsd;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Int32Test {

    @Test
    void testConstructorStoresValue() {
        assertEquals(42, new INT32(42).intValue());
        assertEquals(0, new INT32(0).intValue());
        assertEquals(-123, new INT32(-123).intValue());
    }

    @Test
    void testMinimumSignedValue() {
        assertEquals(Integer.MIN_VALUE, new INT32(Integer.MIN_VALUE).intValue());
    }

    @Test
    void testMaximumSignedValue() {
        assertEquals(Integer.MAX_VALUE, new INT32(Integer.MAX_VALUE).intValue());
    }

    @Test
    void testToStringContainsValue() {
        assertTrue(new INT32(777).toString().contains("777"));
    }

    @Test
    void testToStringMinimumSignedValue() {
        assertEquals("-2147483648", new INT32(Integer.MIN_VALUE).toString());
    }

    @Test
    void testToStringMaximumSignedValue() {
        assertEquals("2147483647", new INT32(Integer.MAX_VALUE).toString());
    }
}