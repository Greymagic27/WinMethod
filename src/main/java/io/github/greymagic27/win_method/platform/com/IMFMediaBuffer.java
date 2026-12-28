package io.github.greymagic27.win_method.platform.com;

import io.github.greymagic27.win_method.COMLibrary;
import io.github.greymagic27.win_method.WinDef.LPDWORD;
import io.github.greymagic27.win_method.WinNT.HRESULT;

/// Represents a block of memory that contains media data. Use this interface to access the data in the buffer
public interface IMFMediaBuffer extends COMLibrary {

    /// Retrieves the allocated size of the buffer
    ///
    /// @param pcbMaxLength Receives the allocated size of the buffer, in bytes
    /// @return The method returns an HRESULT. Possible values include, but are not limited to, {@code S_OK}
    @VTable(7)
    HRESULT GetMaxLength(LPDWORD pcbMaxLength);
}
