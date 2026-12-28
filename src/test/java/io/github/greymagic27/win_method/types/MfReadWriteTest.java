package io.github.greymagic27.win_method.types;

import org.junit.jupiter.api.Test;

import static io.github.greymagic27.win_method.types.MfReadWrite.MF_SOURCE_READERF_ENDOFSTREAM;
import static io.github.greymagic27.win_method.types.MfReadWrite.MF_SOURCE_READERF_ERROR;
import static io.github.greymagic27.win_method.types.MfReadWrite.MF_SOURCE_READER_FIRST_AUDIO_STREAM;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MfReadWriteTest {

    @Test
    void testValues() {
        assertEquals(0xFFFFFFFD, MF_SOURCE_READER_FIRST_AUDIO_STREAM);
        assertEquals(0x1, MF_SOURCE_READERF_ERROR);
        assertEquals(0x2, MF_SOURCE_READERF_ENDOFSTREAM);
    }
}