package io.github.greymagic27.win_method.types;

/// Values defined in mfapi.h
public interface Mfapi {

    /// Version number
    int MF_VERSION = 0x00020070;

    /// Audio major media type
    GuidDef.GUID MFMediaType_Audio = new GuidDef.GUID("73647561-0000-0010-8000-00AA00389B71");

    /// Uncompressed PCM audio
    GuidDef.GUID MFAudioFormat_PCM = new GuidDef.GUID("00000001-0000-0010-8000-00AA00389B71");
    /// Major type GUID for a media type
    ///
    /// The major type defines the overall category of the media data. Major types include video, audio, script, and so forth. For a list of possible values, see [Major Media Types](https://learn.microsoft.com/en-us/windows/win32/medfound/media-type-guids)
    GuidDef.GUID MF_MT_MAJOR_TYPE = new GuidDef.GUID("48EBA18E-F8C9-4687-BF11-0A74C9F96A8F");
    /// Subtype GUID for a media type
    ///
    /// The subtype GUID defines a specific media format type within a major type. For example, within video, the subtypes include RGB-24, RGB-32, UYVY, AYUV, and so forth. Within audio, the subtypes include PCM audio, Windows Media Audio 9, and so forth
    GuidDef.GUID MF_MT_SUBTYPE = new GuidDef.GUID("F7E34C9A-42E8-4714-B74B-CB29D72C35E5");
}
