package io.github.greymagic27.win_method.platform.com;

import io.github.greymagic27.win_method.COMLibrary;
import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.Pointer;
import io.github.greymagic27.win_method.WinDef.LPDWORD;
import io.github.greymagic27.win_method.WinNT.HRESULT;

/// Represents a block of memory that contains media data. Use this interface to access the data in the buffer
public interface IMFMediaBuffer extends COMLibrary {

    /// Retrieves the allocated size of the buffer
    ///
    /// @param pcbMaxLength Receives the allocated size of the buffer, in bytes
    /// @return The method returns an {@link HRESULT}. Possible values include, but are not limited to, {@code S_OK}
    @VTable(7)
    HRESULT GetMaxLength(LPDWORD pcbMaxLength);

    /// Gives the caller access to the memory in the buffer, for reading or writing
    ///
    /// @param ppbBuffer Receives a pointer to the start of the buffer
    /// @param pcbMaxLength Receives the maximum amount of data that can be written to the buffer. This parameter can be NULL. The same value is returned by the {@link #GetMaxLength(LPDWORD)} method
    /// @param pcbCurrentLength Receives the length of the valid data in the buffer, in bytes. This parameter can be NULL. The same value is returned by the {@link #GetCurrentLength(LPDWORD)} method
    /// @return The method returns an {@link HRESULT}. Possible values include, but are not limited to, those in [the following table](https://learn.microsoft.com/en-us/windows/win32/api/mfobjects/nf-mfobjects-imfmediabuffer-lock)
    @VTable(3)
    HRESULT Lock(Pointer ppbBuffer, LPDWORD pcbMaxLength, LPDWORD pcbCurrentLength);

    /// Retrieves the length of the valid data in the buffer
    ///
    ///  @param pcbCurrentLength Receives the length of the valid data, in bytes. If the buffer does not contain any valid data, the value is zero
    /// @return The method returns an {@link HRESULT}. Possible values include, but are not limited to, {@code S_OK}
    @VTable(5)
    HRESULT GetCurrentLength(LPDWORD pcbCurrentLength);

    /// Sets the length of the valid data in the buffer
    ///
    /// @param cbCurrentLength Length of the valid data, in bytes. This value cannot be greater than the allocated size of the buffer, which is returned by the {@link #GetMaxLength(LPDWORD)} method
    /// @return The method returns an {@link HRESULT}. Possible values include, but are not limited to, {@code S_OK} and {@code E_INVALIDARG}
    @VTable(6)
    HRESULT SetCurrentLength(DWORD cbCurrentLength);

    /// Unlocks a buffer that was previously locked. Call this method once for every call to {@link #Lock(Pointer, LPDWORD, LPDWORD)}
    ///
    /// @return The method returns an {@link HRESULT}. Possible values include, but are not limited to, {@code S_OK} and {@code D3DERR_INVALIDCALL}
    @VTable(4)
    HRESULT Unlock();
}
