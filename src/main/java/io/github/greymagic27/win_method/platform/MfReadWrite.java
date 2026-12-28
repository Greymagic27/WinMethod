package io.github.greymagic27.win_method.platform;

import io.github.greymagic27.win_method.Library;
import io.github.greymagic27.win_method.Pointer;
import io.github.greymagic27.win_method.WinNT.HRESULT;
import io.github.greymagic27.win_method.WinNT.LPCWSTR;
import io.github.greymagic27.win_method.platform.com.IMFAttributes;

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
}
