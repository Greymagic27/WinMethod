package io.github.greymagic27.win_method.platform.com;

import io.github.greymagic27.win_method.COMLibrary;
import io.github.greymagic27.win_method.Pointer;
import io.github.greymagic27.win_method.WinNT.HRESULT;

// TODO: javadoc, tests
public interface IMFMediaBuffer extends COMLibrary {

    /// Retrieves the allocated size of the buffer
    ///
    /// @param pcbMaxLength Receives the allocated size of the buffer, in bytes
    /// @return The method returns an HRESULT. Possible values include, but are not limited to, {@code S_OK}
    @VTable(7)
    HRESULT GetMaxLength(Pointer pcbMaxLength);
}
