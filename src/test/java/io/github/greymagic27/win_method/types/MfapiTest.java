package io.github.greymagic27.win_method.types;

import org.junit.jupiter.api.Test;

import static io.github.greymagic27.win_method.types.Mfapi.MFAudioFormat_MP3;
import static io.github.greymagic27.win_method.types.Mfapi.MFAudioFormat_PCM;
import static io.github.greymagic27.win_method.types.Mfapi.MFMediaType_Audio;
import static io.github.greymagic27.win_method.types.Mfapi.MF_MT_AUDIO_AVG_BYTES_PER_SECOND;
import static io.github.greymagic27.win_method.types.Mfapi.MF_MT_AUDIO_BITS_PER_SAMPLE;
import static io.github.greymagic27.win_method.types.Mfapi.MF_MT_AUDIO_BLOCK_ALIGNMENT;
import static io.github.greymagic27.win_method.types.Mfapi.MF_MT_AUDIO_NUM_CHANNELS;
import static io.github.greymagic27.win_method.types.Mfapi.MF_MT_AUDIO_SAMPLES_PER_SECOND;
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
        assertEquals("00000055-0000-0010-8000-00AA00389B71", MFAudioFormat_MP3.toString());
        assertEquals("48EBA18E-F8C9-4687-BF11-0A74C9F96A8F", MF_MT_MAJOR_TYPE.toString());
        assertEquals("F7E34C9A-42E8-4714-B74B-CB29D72C35E5", MF_MT_SUBTYPE.toString());
        assertEquals("F2DEB57F-40FA-4764-AA33-ED4F2D1FF669", MF_MT_AUDIO_BITS_PER_SAMPLE.toString());
        assertEquals("322DE230-9EEB-43BD-AB7A-FF412251541D", MF_MT_AUDIO_BLOCK_ALIGNMENT.toString());
        assertEquals("5FAEEAE7-0290-4C31-9E8A-C534F68D9DBA", MF_MT_AUDIO_SAMPLES_PER_SECOND.toString());
        assertEquals("37E48BF5-645E-4C5B-89DE-ADA9E29B696A", MF_MT_AUDIO_NUM_CHANNELS.toString());
        assertEquals("1AAB75C8-CFEF-451C-AB95-AC034B8E1731", MF_MT_AUDIO_AVG_BYTES_PER_SECOND.toString());
    }
}