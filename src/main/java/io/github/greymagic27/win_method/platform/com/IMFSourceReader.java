package io.github.greymagic27.win_method.platform.com;

import io.github.greymagic27.win_method.COMLibrary;
import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.Pointer;
import io.github.greymagic27.win_method.WinNT.HRESULT;

/// Implemented by the Microsoft Media Foundation source reader object
public interface IMFSourceReader extends COMLibrary {

    /// Sets the media type for a stream
    ///
    /// This media type defines that format that the Source Reader produces as output. It can differ from the native format provided by the media source. See Remarks for more information
    ///
    /// @param dwStreamIndex The stream to configure. The value can be [any of the following](https://learn.microsoft.com/en-us/windows/win32/api/mfreadwrite/nf-mfreadwrite-imfsourcereader-setcurrentmediatype)
    /// @param pdwReserved   Reserved. Set to NULL
    /// @param pMediaType    A pointer to the {@link IMFMediaType} interface of the media type
    /// @return The method returns an HRESULT. Possible values include, but are not limited to, those in [the following table](https://learn.microsoft.com/en-us/windows/win32/api/mfreadwrite/nf-mfreadwrite-imfsourcereader-setcurrentmediatype)
    @VTable(7)
    HRESULT SetCurrentMediaType(DWORD dwStreamIndex, DWORD pdwReserved, IMFMediaType pMediaType);

    /// Gets the current media type for a stream
    ///
    /// @param dwStreamIndex The stream to query. The value can be any [of the following](https://learn.microsoft.com/en-us/windows/win32/api/mfreadwrite/nf-mfreadwrite-imfsourcereader-getcurrentmediatype)
    /// @param ppMediaType   Receives a pointer to the {@link IMFMediaType} interface. The caller must release the interface
    /// @return The method returns an HRESULT. Possible values include, but are not limited to, {@code S_OK} and {@code MF_E_INVALIDSTREAMNUMBER}
    @VTable(6)
    HRESULT GetCurrentMediaType(DWORD dwStreamIndex, Pointer ppMediaType);
}
