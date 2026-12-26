package io.github.greymagic27.win_method.platform;

import io.github.greymagic27.win_method.Library;
import io.github.greymagic27.win_method.Pointer;
import io.github.greymagic27.win_method.WinNT.HRESULT;

/// Interface for Mfplat.dll
public interface MfPlat extends Library {

    /// The instance
    MfPlat INSTANCE = Library.load(MfPlat.class);

    /// Creates an empty media type
    ///
    /// @param ppMfType Receives a pointer to the {@code IMFMediaType} interface. The caller must release the interface
    /// @return If this function succeeds, it returns S_OK. Otherwise, it returns an HRESULT error code
    HRESULT MFCreateMediaType(Pointer ppMfType);
}
