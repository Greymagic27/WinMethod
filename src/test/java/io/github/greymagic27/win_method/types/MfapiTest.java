package io.github.greymagic27.win_method.types;

import org.junit.jupiter.api.Test;

import static io.github.greymagic27.win_method.types.Mfapi.MF_VERSION;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MfapiTest {

    @Test
    void testValues() {
        assertEquals(0x00020070, MF_VERSION);
    }
}