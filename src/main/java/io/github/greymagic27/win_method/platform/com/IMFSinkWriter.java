package io.github.greymagic27.win_method.platform.com;

import io.github.greymagic27.win_method.COMLibrary;
import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.WinDef.LPDWORD;
import io.github.greymagic27.win_method.WinNT.HRESULT;

/// Implemented by the Microsoft Media Foundation sink writer object
public interface IMFSinkWriter extends COMLibrary {

    /// Delivers a sample to the sink writer
    ///
    /// @param dwStreamIndex The zero-based index of the stream for this sample
    /// @param pSample A pointer to the {@link IMFSample} interface of the sample
    /// @return The method returns an {@link HRESULT}. Possible values include, but are not limited to, {@code S_OK} and {@code MF_E_INVALIDREQUEST}
    @VTable(6)
    HRESULT WriteSample(DWORD dwStreamIndex, IMFSample pSample);

    /// Adds a stream to the sink writer
    ///
    /// @param pTargetMediaType A pointer to the {@link IMFMediaType} interface of a media type. This media type specifies the format of the samples that will be written to the file. It does not need to match the input format. To set the input format, call {@link #SetInputMediaType(DWORD, IMFMediaType, IMFAttributes)}
    /// @param pdwStreamIndex Receives the zero-based index of the new stream
    /// @return If this method succeeds, it returns {@code S_OK}. Otherwise, it returns an {@link HRESULT} error code
    @VTable(3)
    HRESULT AddStream(IMFMediaType pTargetMediaType, LPDWORD pdwStreamIndex);

    /// Sets the input format for a stream on the sink writer
    ///
    /// @param dwStreamIndex The zero-based index of the stream. The index is received by the {@code pdwStreamIndex} parameter of the {@link #AddStream(IMFMediaType, LPDWORD)} method
    /// @param pInputMediaType A pointer to the {@link IMFMediaType} interface of a media type. The media type specifies the input format
    /// @param pEncodingParameters A pointer to the {@link IMFAttributes} interface of an attribute store. Use the attribute store to configure the encoder. This parameter can be NULL
    /// @return The method returns an HRESULT. Possible values include, but are not limited to, those in [the following table](https://learn.microsoft.com/en-us/windows/win32/api/mfreadwrite/nf-mfreadwrite-imfsinkwriter-setinputmediatype)
    @SuppressWarnings("InvalidParam")
    @VTable(4)
    HRESULT SetInputMediaType(DWORD dwStreamIndex, IMFMediaType pInputMediaType, IMFAttributes pEncodingParameters);

    /// Initialises the sink writer for writing
    ///
    ///  @return The method returns an {@link HRESULT}. Possible values include, but are not limited to, {@code S_OK} and {@code MF_E_INVALIDREQUEST}
    @VTable(5)
    HRESULT BeginWriting();

    /// Completes all writing operations on the sink writer
    ///
    /// @return If this method succeeds, it returns {@code S_OK}. Otherwise, it returns an {@link HRESULT} error code
    @VTable(11)
    HRESULT Finalize();
}
