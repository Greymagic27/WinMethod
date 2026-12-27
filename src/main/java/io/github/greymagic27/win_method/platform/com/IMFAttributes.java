package io.github.greymagic27.win_method.platform.com;

import io.github.greymagic27.win_method.COMLibrary;
import io.github.greymagic27.win_method.Pointer;
import io.github.greymagic27.win_method.WinNT.HRESULT;

// TODO: javadoc, tests
public interface IMFAttributes extends COMLibrary {

    /// Retrieves the number of attributes that are set on this object
    ///
    /// @param pcItems Receives the number of attributes. This parameter must not be NULL. If this parameter is NULL, an access violation occurs
    /// @return The method returns an {@link HRESULT}. Possible values include, but are not limited to, {@code S_OK}
    @VTable(30)
    HRESULT GetCount(Pointer pcItems);
}
