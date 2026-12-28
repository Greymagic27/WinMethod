package io.github.greymagic27.win_method.WinNT;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LongLongTest {

    @Test
    void testConstructorStoresValue() {
        assertEquals(42L, new LONGLONG(42L).longValue());
        assertEquals(0L, new LONGLONG(0L).longValue());
        assertEquals(-123L, new LONGLONG(-123L).longValue());
    }

    @Test
    void testMinimumSignedValue() {
        assertEquals(Long.MIN_VALUE, new LONGLONG(Long.MIN_VALUE).longValue());
    }

    @Test
    void testMaximumSignedValue() {
        assertEquals(Long.MAX_VALUE, new LONGLONG(Long.MAX_VALUE).longValue());
    }

    @Test
    void testToStringContainsValue() {
        assertTrue(new LONGLONG(777L).toString().contains("777"));
    }

    @Test
    void testToStringMinimumSignedValue() {
        assertEquals("-9223372036854775808", new LONGLONG(Long.MIN_VALUE).toString());
    }

    @Test
    void testToStringMaximumSignedValue() {
        assertEquals("9223372036854775807", new LONGLONG(Long.MAX_VALUE).toString());
    }
}