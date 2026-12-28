package io.github.greymagic27.win_method.types;

import org.junit.jupiter.api.Test;

import static io.github.greymagic27.win_method.types.Mfapi.MFAudioFormat_PCM;
import static io.github.greymagic27.win_method.types.Mfapi.MFMediaType_Audio;
import static io.github.greymagic27.win_method.types.Mfapi.MF_MT_MAJOR_TYPE;
import static io.github.greymagic27.win_method.types.Mfapi.MF_MT_SUBTYPE;
import static io.github.greymagic27.win_method.types.Mfapi.MF_VERSION;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MfapiTest {

    @Test
    void testValues() {
        assertEquals(0x00020070, MF_VERSION);
        assertEquals("73647561-0000-0010-8000-00AA00389B71", MFMediaType_Audio.toString());
        assertEquals("00000001-0000-0010-8000-00AA00389B71", MFAudioFormat_PCM.toString());
        assertEquals("48EBA18E-F8C9-4687-BF11-0A74C9F96A8F", MF_MT_MAJOR_TYPE.toString());
        assertEquals("F7E34C9A-42E8-4714-B74B-CB29D72C35E5", MF_MT_SUBTYPE.toString());
    }
}