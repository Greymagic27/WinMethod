package io.github.greymagic27.win_method.types;

import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.Structure;
import io.github.greymagic27.win_method.WinDef.HWND;
import io.github.greymagic27.win_method.WinNT.LPCWSTR;
import io.github.greymagic27.win_method.WinNT.LPWSTR;
import io.github.greymagic27.win_method.WinNT.PVOID;
import io.github.greymagic27.win_method.platform.Kernel32;

/// Values defined in dpapi.h
public interface DpApi {

    /// This flag is used for remote situations where the user interface (UI) is not an option. When this flag is set and UI is specified for either the protect or unprotect operation, the operation fails and {@link Kernel32#GetLastError()} returns the {@code ERROR_PASSWORD_RESTRICTION} code
    int CRYPTPROTECT_UI_FORBIDDEN = 0x1;

    /// The CRYPTPROTECT_PROMPTSTRUCT structure provides the text of a prompt and information about when and where that prompt is to be displayed when using the {@link io.github.greymagic27.win_method.platform.Crypt32#CryptProtectData(WinCrypt.DATA_BLOB, LPCWSTR, WinCrypt.DATA_BLOB, PVOID, CRYPTPROTECT_PROMPTSTRUCT, DWORD, WinCrypt.DATA_BLOB)} and {@link io.github.greymagic27.win_method.platform.Crypt32#CryptUnprotectData(WinCrypt.DATA_BLOB, LPWSTR, WinCrypt.DATA_BLOB, PVOID, CRYPTPROTECT_PROMPTSTRUCT, DWORD, WinCrypt.DATA_BLOB)} functions
    @Structure.AutoFieldOrder
    class CRYPTPROTECT_PROMPTSTRUCT extends Structure {
        /// The size, in bytes, of this structure
        public DWORD cbSize;
        /// DWORD flags that indicate when prompts to the user are to be displayed. Current dwPromptFlags values are [as follows](https://learn.microsoft.com/en-us/windows/win32/api/dpapi/ns-dpapi-cryptprotect_promptstruct)
        public DWORD dwPromptFlags;
        /// Window handle to the parent window
        public HWND hwndApp;
        /// A string containing the text of a prompt to be displayed
        public LPCWSTR szPrompt;
    }
}
