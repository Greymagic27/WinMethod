package io.github.greymagic27.win_method.types;

/// Values defined in mfapi.h
public interface Mfapi {

    /// Version number
    int MF_VERSION = 0x00020070;

    /// Audio major media type
    GuidDef.GUID MFMediaType_Audio = new GuidDef.GUID("73647561-0000-0010-8000-00AA00389B71");

    /// Uncompressed PCM audio
    GuidDef.GUID MFAudioFormat_PCM = new GuidDef.GUID("00000001-0000-0010-8000-00AA00389B71");

    /// MPEG Audio Layer-3 (MP3)
    GuidDef.GUID MFAudioFormat_MP3 = new GuidDef.GUID("00000055-0000-0010-8000-00AA00389B71");

    /// Major type GUID for a media type
    ///
    /// The major type defines the overall category of the media data. Major types include video, audio, script, and so forth. For a list of possible values, see [Major Media Types](https://learn.microsoft.com/en-us/windows/win32/medfound/media-type-guids)
    GuidDef.GUID MF_MT_MAJOR_TYPE = new GuidDef.GUID("48EBA18E-F8C9-4687-BF11-0A74C9F96A8F");
    /// Subtype GUID for a media type
    ///
    /// The subtype GUID defines a specific media format type within a major type. For example, within video, the subtypes include RGB-24, RGB-32, UYVY, AYUV, and so forth. Within audio, the subtypes include PCM audio, Windows Media Audio 9, and so forth
    GuidDef.GUID MF_MT_SUBTYPE = new GuidDef.GUID("F7E34C9A-42E8-4714-B74B-CB29D72C35E5");

    /// Number of bits per audio sample in an audio media type
    ///
    /// This attribute corresponds to the wBitsPerSample member of the {@link io.github.greymagic27.win_method.types.MmeApi.WAVEFORMATEX} structure
    GuidDef.GUID MF_MT_AUDIO_BITS_PER_SAMPLE = new GuidDef.GUID("F2DEB57F-40FA-4764-AA33-ED4F2D1FF669");

    /// Block alignment, in bytes, for an audio media type. The block alignment is the minimum atomic unit of data for the audio format
    ///
    /// For PCM audio formats, the block alignment is equal to the number of audio channels multiplied by the number of bytes per audio sample
    GuidDef.GUID MF_MT_AUDIO_BLOCK_ALIGNMENT = new GuidDef.GUID("322DE230-9EEB-43BD-AB7A-FF412251541D");

    /// Number of audio samples per second in an audio media type
    ///
    /// This attribute corresponds to the nSamplesPerSec member of the {@link io.github.greymagic27.win_method.types.MmeApi.WAVEFORMATEX} structure
    GuidDef.GUID MF_MT_AUDIO_SAMPLES_PER_SECOND = new GuidDef.GUID("5FAEEAE7-0290-4C31-9E8A-C534F68D9DBA");

    /// Number of audio channels in an audio media type
    ///
    /// This attribute corresponds to the nChannels member of the {@link io.github.greymagic27.win_method.types.MmeApi.WAVEFORMATEX} structure
    GuidDef.GUID MF_MT_AUDIO_NUM_CHANNELS = new GuidDef.GUID("37E48BF5-645E-4C5B-89DE-ADA9E29B696A");

    /// Average number of bytes per second in an audio media type
    ///
    /// This attribute corresponds to the nAvgBytesPerSec member of the {@link io.github.greymagic27.win_method.types.MmeApi.WAVEFORMATEX} structure
    GuidDef.GUID MF_MT_AUDIO_AVG_BYTES_PER_SECOND = new GuidDef.GUID("1AAB75C8-CFEF-451C-AB95-AC034B8E1731");
}
