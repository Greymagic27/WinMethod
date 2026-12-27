package io.github.greymagic27.win_method.platform.com;

import io.github.greymagic27.win_method.COMLibrary;
import io.github.greymagic27.win_method.Pointer;
import io.github.greymagic27.win_method.WinNT.HRESULT;

// TODO: javadoc, tests
public interface IMFSample extends COMLibrary, IMFAttributes {

    /// Retrieves the number of buffers in the sample
    ///
    /// @param pdwBufferCount Receives the number of buffers in the sample. A sample might contain zero buffers
    /// @return The method returns an {@link HRESULT}. Possible values include, but are not limited to, {@code S_OK}
    @VTable(39)
    HRESULT GetBufferCount(Pointer pdwBufferCount);
}
