package io.github.greymagic27.win_method.platform;

import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.Library;
import io.github.greymagic27.win_method.WinDef.LPVOID;
import io.github.greymagic27.win_method.WinNT.HRESULT;

/// Interface for Ole32.dll
public interface Ole32 extends Library {

    /// The instance
    Ole32 INSTANCE = Library.load(Ole32.class);

    /// Initialises the COM library for use by the calling thread, sets the thread's concurrency model, and creates a new apartment for the thread if one is required
    ///
    /// @param pvReserved This parameter is reserved and must be NULL
    /// @param dwCoInit   The concurrency model and initialisation options for the thread. Values for this parameter are taken from the [COINIT enumeration](https://learn.microsoft.com/en-us/windows/win32/api/objbase/ne-objbase-coinit). Any combination of values from COINIT can be used, except that the {@link io.github.greymagic27.win_method.types.Objbase#COINIT_APARTMENTTHREADED} and {@link io.github.greymagic27.win_method.types.Objbase#COINIT_MULTITHREADED} flags cannot both be set. The default is {@link io.github.greymagic27.win_method.types.Objbase#COINIT_MULTITHREADED}
    /// @return This function can return the standard return values E_INVALIDARG, E_OUTOFMEMORY, and E_UNEXPECTED, as well as [the following values](https://learn.microsoft.com/en-us/windows/win32/api/combaseapi/nf-combaseapi-coinitializeex)
    HRESULT CoInitializeEx(LPVOID pvReserved, DWORD dwCoInit);

    /// Closes the COM library on the current thread, unloads all DLLs loaded by the thread, frees any other resources that the thread maintains, and forces all RPC connections on the thread to close
    void CoUninitialize();
}
