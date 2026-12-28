package io.github.greymagic27.win_method.types;

import org.junit.jupiter.api.Test;

import static io.github.greymagic27.win_method.types.Mfobjects.MF_ATTRIBUTE_UINT32;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MfobjectsTest {

    @Test
    void testValues() {
        assertEquals(19, MF_ATTRIBUTE_UINT32);
    }
}