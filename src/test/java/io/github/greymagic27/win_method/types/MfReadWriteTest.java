package io.github.greymagic27.win_method.types;

import org.junit.jupiter.api.Test;

import static io.github.greymagic27.win_method.types.MfReadWrite.MF_SOURCE_READER_FIRST_AUDIO_STREAM;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MfReadWriteTest {

    @Test
    void testValues() {
        assertEquals(0xFFFFFFFD, MF_SOURCE_READER_FIRST_AUDIO_STREAM);
    }
}