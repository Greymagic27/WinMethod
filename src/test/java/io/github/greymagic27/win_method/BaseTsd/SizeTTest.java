package io.github.greymagic27.win_method.BaseTsd;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SizeTTest {

    @Test
    void testIsSubClassOfULongPtr() {
        assertInstanceOf(ULONG_PTR.class, new SIZE_T(1));
    }

    @Test
    void testConstructorStoresValue() {
        assertEquals(42L, new SIZE_T(42).longValue());
        assertEquals(0L, new SIZE_T(0).longValue());
        assertEquals(-123L, new SIZE_T(-123).longValue());
    }

    @Test
    void testBoundaryValues() {
        assertEquals(-1L, new SIZE_T(-1L).longValue());
        assertEquals(Long.MAX_VALUE, new SIZE_T(Long.MAX_VALUE).longValue());
        assertEquals(Long.MIN_VALUE, new SIZE_T(Long.MIN_VALUE).longValue());
    }

    @Test
    void testToStringContainsValue() {
        assertTrue(new SIZE_T(777).toString().contains("777"));
    }
}