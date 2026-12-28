package io.github.greymagic27.win_method.platform.com;

import io.github.greymagic27.win_method.COMLibrary;
import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.Pointer;
import io.github.greymagic27.win_method.WinDef.LPDWORD;
import io.github.greymagic27.win_method.WinNT.HRESULT;
import io.github.greymagic27.win_method.WinNT.PLONGLONG;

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

    /// Reads the next sample from the media source
    ///
    /// @param dwStreamIndex        The stream to pull data from. The value can be any [of the following](https://learn.microsoft.com/en-us/windows/win32/api/mfreadwrite/nf-mfreadwrite-imfsourcereader-readsample)
    /// @param dwControlFlags       A bitwise OR of zero or more flags from the [MF_SOURCE_READER_CONTROL_FLAG](https://learn.microsoft.com/en-us/windows/desktop/api/mfreadwrite/ne-mfreadwrite-mf_source_reader_control_flag) enumeration
    /// @param pdwActualStreamIndex Receives the zero-based index of the stream
    /// @param pdwStreamFlags       Receives a bitwise OR of zero or more flags from the [MF_SOURCE_READER_FLAG](https://learn.microsoft.com/en-us/windows/desktop/api/mfreadwrite/ne-mfreadwrite-mf_source_reader_flag) enumeration
    /// @param pllTimestamp         Receives the time stamp of the sample, or the time of the stream event indicated in {@code pdwStreamFlags}. The time is given in 100-nanosecond units
    /// @param ppSample             Receives a pointer to the {@link IMFSample} interface or the value NULL. If this parameter receives a non-NULL pointer, the caller must release the interface
    /// @return The method returns an {@link HRESULT}. Possible values include, but are not limited to, those in [the following table](https://learn.microsoft.com/en-us/windows/win32/api/mfreadwrite/nf-mfreadwrite-imfsourcereader-readsample)
    @VTable(9)
    HRESULT ReadSample(DWORD dwStreamIndex, DWORD dwControlFlags, LPDWORD pdwActualStreamIndex, LPDWORD pdwStreamFlags, PLONGLONG pllTimestamp, Pointer ppSample);
}
