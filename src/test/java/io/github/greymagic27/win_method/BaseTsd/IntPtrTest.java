package io.github.greymagic27.win_method.BaseTsd;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class IntPtrTest {

    @Test
    void testConstructorStoresValue() {
        assertEquals(42L, new INT_PTR(42).longValue());
        assertEquals(0L, new INT_PTR(0).longValue());
        assertEquals(-123L, new INT_PTR(-123).longValue());
    }

    @Test
    void testMaximumUnsignedValue() {
        assertEquals(-1L, new INT_PTR(-1).longValue());
    }

    @Test
    void testToStringContainsValue() {
        assertTrue(new INT_PTR(777).toString().contains("777"));
    }
}