package io.github.greymagic27.win_method.platform;

import io.github.greymagic27.win_method.Library;
import io.github.greymagic27.win_method.Pointer;
import io.github.greymagic27.win_method.WinNT.HRESULT;
import io.github.greymagic27.win_method.WinNT.LPCWSTR;
import io.github.greymagic27.win_method.platform.com.IMFAttributes;
import io.github.greymagic27.win_method.platform.com.IMFByteStream;

/// Interface for Mfreadwrite.dll
public interface MfReadWrite extends Library {

    /// The instance
    MfReadWrite INSTANCE = Library.load(MfReadWrite.class);

    /// Creates the source reader from a URL
    ///
    /// @param pwszURL        The URL of a media file to open
    /// @param pAttributes    Pointer to the {@link IMFAttributes} interface. You can use this parameter to configure the source reader. This parameter can be NULL
    /// @param ppSourceReader Receives a pointer to the {@link io.github.greymagic27.win_method.platform.com.IMFSourceReader} interface. The caller must release the interface
    /// @return If this function succeeds, it returns {@code S_OK}. Otherwise, it returns an {@link HRESULT} error code
    HRESULT MFCreateSourceReaderFromURL(LPCWSTR pwszURL, IMFAttributes pAttributes, Pointer ppSourceReader);

    /// Creates the sink writer from a URL or byte stream
    ///
    /// @param pwszOutputURL A null-terminated string that contains the URL of the output file. This parameter can be NULL
    /// @param pByteStream Pointer to the {@link IMFByteStream} interface of a byte stream. This parameter can be NULL. If this parameter is a valid pointer, the sink writer writes to the provided byte stream. (The byte stream must be writable.) Otherwise, if pByteStream is NULL, the sink writer creates a new file named pwszOutputURL
    /// @param pAttributes Pointer to the {@link IMFAttributes} interface. You can use this parameter to configure the sink writer. For more information, see [Sink Writer Attributes](https://learn.microsoft.com/en-us/windows/desktop/medfound/sink-writer-attributes). This parameter can be NULL
    /// @param ppSinkWriter Receives a pointer to the {@link io.github.greymagic27.win_method.platform.com.IMFSinkWriter} interface. The caller must release the interface
    /// @return This function can return one of these values: {@code S_OK} or {@code MF_E_NOT_FOUND}
    HRESULT MFCreateSinkWriterFromURL(LPCWSTR pwszOutputURL, IMFByteStream pByteStream, IMFAttributes pAttributes, Pointer ppSinkWriter);
}
