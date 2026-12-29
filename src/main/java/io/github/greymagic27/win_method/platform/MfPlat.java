package io.github.greymagic27.win_method.platform;

import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.Library;
import io.github.greymagic27.win_method.Pointer;
import io.github.greymagic27.win_method.WinDef.ULONG;
import io.github.greymagic27.win_method.WinNT.HRESULT;

/// Interface for Mfplat.dll
public interface MfPlat extends Library {

    /// The instance
    MfPlat INSTANCE = Library.load(MfPlat.class);

    /// Creates an empty media type
    ///
    /// @param ppMfType Receives a pointer to the {@link io.github.greymagic27.win_method.platform.com.IMFMediaType} interface. The caller must release the interface
    /// @return If this function succeeds, it returns S_OK. Otherwise, it returns an {@link HRESULT} error code
    HRESULT MFCreateMediaType(Pointer ppMfType);

    /// Allocates system memory and creates a media buffer to manage it
    ///
    /// @param cbMaxLength Size of the buffer, in bytes
    /// @param ppBuffer    Receives a pointer to the {@link io.github.greymagic27.win_method.platform.com.IMFMediaBuffer} interface of the media buffer. The caller must release the interface
    /// @return The function returns an {@link HRESULT}. Possible values include, but are not limited to, {@code S_OK} and {@code E_OUTOFMEMORY}
    HRESULT MFCreateMemoryBuffer(DWORD cbMaxLength, Pointer ppBuffer);

    /// Creates an empty media sample
    ///
    /// @param ppIMFSample Receives a pointer to the {@link io.github.greymagic27.win_method.platform.com.IMFSample} interface of the media sample. The caller must release the interface
    /// @return The function returns an {@link HRESULT}. Possible values include, but are not limited to, {@code S_OK}
    HRESULT MFCreateSample(Pointer ppIMFSample);

    /// Initialises Microsoft Media Foundation
    ///
    /// @param version Version number. Use the value {@link io.github.greymagic27.win_method.types.Mfapi#MF_VERSION}, defined in {@link io.github.greymagic27.win_method.types.Mfapi}
    /// @param dwFlags This parameter is optional when using C++ but required in C. The value must be one of [the following flags](https://learn.microsoft.com/en-us/windows/win32/api/mfapi/nf-mfapi-mfstartup)
    /// @return The function returns an {@link HRESULT}. Possible values include, but are not limited to, those in [the following table](https://learn.microsoft.com/en-us/windows/win32/api/mfapi/nf-mfapi-mfstartup)
    HRESULT MFStartup(ULONG version, DWORD dwFlags);

    /// Shuts down the Microsoft Media Foundation platform. Call this function once for every call to {@link #MFStartup(ULONG, DWORD)}. Do not call this function from work queue threads
    ///
    /// @return If this function succeeds, it returns S_OK. Otherwise, it returns an {@link HRESULT} error code
    HRESULT MFShutdown();
}
