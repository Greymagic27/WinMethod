package io.github.greymagic27.win_method.platform.com;

import io.github.greymagic27.win_method.COMLibrary;
import io.github.greymagic27.win_method.Pointer;
import io.github.greymagic27.win_method.WinNT.HRESULT;

/// Provides a generic way to store key/value pairs on an object. The keys are GUIDs, and the values can be any of the following data types: UINT32, UINT64, double, GUID, wide-character string, byte array, or IUnknown pointer. The standard implementation of this interface holds a thread lock while values are added, deleted, or retrieved
public interface IMFAttributes extends COMLibrary {

    /// Retrieves the number of attributes that are set on this object
    ///
    /// @param pcItems Receives the number of attributes. This parameter must not be NULL. If this parameter is NULL, an access violation occurs
    /// @return The method returns an {@link HRESULT}. Possible values include, but are not limited to, {@code S_OK}
    @VTable(30)
    HRESULT GetCount(Pointer pcItems);
}
