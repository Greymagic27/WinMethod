package io.github.greymagic27.win_method.types;

import io.github.greymagic27.win_method.WinNT.HRESULT;
import io.github.greymagic27.win_method.WinNT.LONG;

/// Values defined in winerror.h
public interface WinError {

    /// Used to provide a means of handling error codes from functions in the Windows API as an {@link HRESULT}
    int FACILITY_WIN32 = 7;

    /// General access denied error
    int E_ACCESSDENIED = new HRESULT(0x80070005).intValue();

    /// Access is denied
    int ERROR_ACCESS_DENIED = new LONG(5).intValue();

    /// Invalid window handle
    int ERROR_INVALID_WINDOW_HANDLE = new LONG(1400).intValue();
}
