package io.github.greymagic27.win_method.platform.com;

import io.github.greymagic27.win_method.COMLibrary;
import io.github.greymagic27.win_method.Pointer;
import io.github.greymagic27.win_method.WinDef.LPDWORD;
import io.github.greymagic27.win_method.WinNT.HRESULT;

/// Represents a media sample, which is a container object for media data. For video, a sample typically contains one video frame. For audio data, a sample typically contains multiple audio samples, rather than a single sample of audio
public interface IMFSample extends COMLibrary, IMFAttributes {

    /// Retrieves the number of buffers in the sample
    ///
    /// @param pdwBufferCount Receives the number of buffers in the sample. A sample might contain zero buffers
    /// @return The method returns an {@link HRESULT}. Possible values include, but are not limited to, {@code S_OK}
    @VTable(39)
    HRESULT GetBufferCount(LPDWORD pdwBufferCount);

    /// Converts a sample with multiple buffers into a sample with a single buffer
    ///
    /// @param ppBuffer Receives a {@link Pointer} to the {@link IMFMediaBuffer} interface. The caller must release the interface
    /// @return The method returns an {@link HRESULT}. Possible values include, but are not limited to, {@code S_OK} and {@code E_UNEXPECTED}
    @VTable(41)
    HRESULT ConvertToContiguousBuffer(Pointer ppBuffer);

    /// Adds a buffer to the end of the list of buffers in the sample
    ///
    /// @param pBuffer {@link Pointer} to the buffer's {@link IMFMediaBuffer} interface
    /// @return The method returns an {@link HRESULT}. Possible values include, but are not limited to, {@code S_OK} and {@code E_INVALIDARG}
    @VTable(42)
    HRESULT AddBuffer(IMFMediaBuffer pBuffer);
}
