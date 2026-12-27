package io.github.greymagic27.win_method.types;

import org.junit.jupiter.api.Test;

import static io.github.greymagic27.win_method.types.Objbase.COINIT_APARTMENTTHREADED;
import static io.github.greymagic27.win_method.types.Objbase.COINIT_MULTITHREADED;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ObjbaseTest {

    @Test
    void testValues() {
        assertEquals(0x2, COINIT_APARTMENTTHREADED);
        assertEquals(0x0, COINIT_MULTITHREADED);
    }
}