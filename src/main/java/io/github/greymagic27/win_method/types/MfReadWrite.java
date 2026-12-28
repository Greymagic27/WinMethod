package io.github.greymagic27.win_method.types;

/// Values defined in mfreadwrite.h
public interface MfReadWrite {

    /// The first audio stream
    int MF_SOURCE_READER_FIRST_AUDIO_STREAM = 0xFFFFFFFD;

    /// An error occurred. If you receive this flag, do not make any further calls to {@link io.github.greymagic27.win_method.platform.com.IMFSourceReader} methods
    int MF_SOURCE_READERF_ERROR = 0x1;
    /// The source reader reached the end of the stream
    int MF_SOURCE_READERF_ENDOFSTREAM = 0x2;
}
