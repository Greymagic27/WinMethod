package io.github.greymagic27.win_method.platform.com;

import io.github.greymagic27.win_method.BaseTsd.PUINT32;
import io.github.greymagic27.win_method.BaseTsd.UINT32;
import io.github.greymagic27.win_method.COMLibrary;
import io.github.greymagic27.win_method.Pointer;
import io.github.greymagic27.win_method.WinNT.HRESULT;
import io.github.greymagic27.win_method.types.GuidDef;

/// Provides a generic way to store key/value pairs on an object. The keys are GUIDs, and the values can be any of the following data types: UINT32, UINT64, double, GUID, wide-character string, byte array, or IUnknown pointer. The standard implementation of this interface holds a thread lock while values are added, deleted, or retrieved
public interface IMFAttributes extends COMLibrary {

    /// Retrieves the number of attributes that are set on this object
    ///
    /// @param pcItems Receives the number of attributes. This parameter must not be NULL. If this parameter is NULL, an access violation occurs
    /// @return The method returns an {@link HRESULT}. Possible values include, but are not limited to, {@code S_OK}
    @VTable(30)
    HRESULT GetCount(PUINT32 pcItems);

    /// Associates a GUID value with a key
    ///
    /// @param guidKey   GUID that identifies the value to set. If this key already exists, the method overwrites the old value
    /// @param guidValue New value for this key
    /// @return The method returns an {@link HRESULT}. Possible values include, but are not limited to, {@code S_OK} and {@code E_OUTOFMEMORY}
    @VTable(24)
    HRESULT SetGUID(GuidDef.GUID guidKey, GuidDef.GUID guidValue);

    /// Retrieves a GUID value associated with a key
    ///
    /// @param guidKey    GUID that identifies which value to retrieve. The attribute type must be {@code MF_ATTRIBUTE_GUID}
    /// @param pguidValue Receives a GUID value. If the key is found and the data type is GUID, the method copies the value into this parameter. Otherwise, the original value of this parameter is not changed
    /// @return The method returns an {@link HRESULT}. Possible values include, but are not limited to, {@code S_OK}, {@code MF_E_ATTRIBUTENOTFOUND} and {@code MF_E_INVALIDTYPE}
    @VTable(10)
    HRESULT GetGUID(GuidDef.GUID guidKey, Pointer pguidValue);

    /// Associates a UINT32 value with a key
    ///
    /// @param guidKey GUID that identifies the value to set. If this key already exists, the method overwrites the old value
    /// @param unValue New value for this key
    /// @return The method returns an {@link HRESULT}. Possible values include, but are not limited to, {@code S_OK}
    @VTable(21)
    HRESULT SetUINT32(GuidDef.GUID guidKey, UINT32 unValue);

    /// Retrieves a UINT32 value associated with a key
    ///
    /// @param guidkey  GUID that identifies which value to retrieve. The attribute type must be {@link io.github.greymagic27.win_method.types.Mfobjects#MF_ATTRIBUTE_UINT32}
    /// @param punValue Receives a UINT32 value. If the key is found and the data type is UINT32, the method copies the value into this parameter. Otherwise, the original value of this parameter is not changed
    /// @return The method returns an {@link HRESULT}. Possible values include, but are not limited to, those in [the following table](https://learn.microsoft.com/en-us/windows/win32/api/mfobjects/nf-mfobjects-imfattributes-getuint32)
    @VTable(7)
    HRESULT GetUINT32(GuidDef.GUID guidkey, PUINT32 punValue);
}
