package io.github.greymagic27.win_method.platform;

import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.Library;
import io.github.greymagic27.win_method.WinDef.BOOL;
import io.github.greymagic27.win_method.WinDef.HLOCAL;
import io.github.greymagic27.win_method.WinNT.LPCWSTR;
import io.github.greymagic27.win_method.WinNT.LPWSTR;
import io.github.greymagic27.win_method.WinNT.PVOID;
import io.github.greymagic27.win_method.types.DpApi;
import io.github.greymagic27.win_method.types.WinCrypt;

/// Interface for Crypt32.dll
public interface Crypt32 extends Library {

    /// The instance
    Crypt32 INSTANCE = Library.load(Crypt32.class);

    /// The CryptProtectData function performs encryption on the data in a {@link io.github.greymagic27.win_method.types.WinCrypt.DATA_BLOB} structure. Typically, only a user with the same logon credential as the user who encrypted the data can decrypt the data. In addition, the encryption and decryption usually must be done on the same computer
    ///
    /// @param pDataIn          A pointer to a {@link io.github.greymagic27.win_method.types.WinCrypt.DATA_BLOB} structure that contains the plaintext to be encrypted
    /// @param szDataDescr      A string with a readable description of the data to be encrypted. This description string is included with the encrypted data. This parameter is optional and can be set to NULL
    /// @param pOptionalEntropy A pointer to a {@link io.github.greymagic27.win_method.types.WinCrypt.DATA_BLOB} structure that contains a password or other additional entropy used to encrypt the data. The {@link io.github.greymagic27.win_method.types.WinCrypt.DATA_BLOB} structure used in the encryption phase must also be used in the decryption phase. This parameter can be set to NULL for no additional entropy
    /// @param pvReserved       Reserved for future use and must be set to NULL
    /// @param pPromptStruct    A pointer to a {@link io.github.greymagic27.win_method.types.DpApi.CRYPTPROTECT_PROMPTSTRUCT} structure that provides information about where and when prompts are to be displayed and what the content of those prompts should be. This parameter can be set to NULL in both the encryption and decryption phases
    /// @param dwFlags          This parameter can be one of [the following flags](https://learn.microsoft.com/en-us/windows/win32/api/dpapi/nf-dpapi-cryptprotectdata). If no flags are required, this parameter can be set to 0
    /// @param pDataOut         A pointer to a {@link io.github.greymagic27.win_method.types.WinCrypt.DATA_BLOB} structure that receives the encrypted data. When you have finished using the {@link io.github.greymagic27.win_method.types.WinCrypt.DATA_BLOB} structure, free its {@link io.github.greymagic27.win_method.types.WinCrypt.DATA_BLOB#pbData} member by calling the {@link Kernel32#LocalFree(HLOCAL)} function
    /// @return If the function succeeds, the function returns TRUE. If the function fails, it returns FALSE
    BOOL CryptProtectData(WinCrypt.DATA_BLOB pDataIn, LPCWSTR szDataDescr, WinCrypt.DATA_BLOB pOptionalEntropy, PVOID pvReserved, DpApi.CRYPTPROTECT_PROMPTSTRUCT pPromptStruct, DWORD dwFlags, WinCrypt.DATA_BLOB pDataOut);

    /// The CryptUnprotectData function decrypts and does an integrity check of the data in a {@link io.github.greymagic27.win_method.types.WinCrypt.DATA_BLOB} structure. Usually, the only user who can decrypt the data is a user with the same logon credentials as the user who encrypted the data. In addition, the encryption and decryption must be done on the same computer
    ///
    /// @param pDataIn          A pointer to a {@link io.github.greymagic27.win_method.types.WinCrypt.DATA_BLOB} structure that holds the encrypted data. The {@link io.github.greymagic27.win_method.types.WinCrypt.DATA_BLOB} structure's {@link io.github.greymagic27.win_method.types.WinCrypt.DATA_BLOB#cbData} member holds the length of the pbData member's byte string that contains the text to be encrypted
    /// @param ppszDataDescr    A pointer to a string-readable description of the encrypted data included with the encrypted data. This parameter can be set to NULL. When you have finished using ppszDataDescr, free it by calling the {@link Kernel32#LocalFree(HLOCAL)} function
    /// @param pOptionalEntropy A pointer to a {@link io.github.greymagic27.win_method.types.WinCrypt.DATA_BLOB} structure that contains a password or other additional entropy used when the data was encrypted. This parameter can be set to NULL; however, if an optional entropy {@link io.github.greymagic27.win_method.types.WinCrypt.DATA_BLOB} structure was used in the encryption phase, that same {@link io.github.greymagic27.win_method.types.WinCrypt.DATA_BLOB} structure must be used for the decryption phase
    /// @param pvReserved       This parameter is reserved for future use and must be set to NULL
    /// @param pPromptStruct    A pointer to a {@link io.github.greymagic27.win_method.types.DpApi.CRYPTPROTECT_PROMPTSTRUCT} structure that provides information about where and when prompts are to be displayed and what the content of those prompts should be. This parameter can be set to NULL
    /// @param dwFlags          A DWORD value that specifies options for this function. This parameter can be zero, in which case no option is set, or [the following flag](https://learn.microsoft.com/en-us/windows/win32/api/dpapi/nf-dpapi-cryptunprotectdata)
    /// @param pDataOut         A pointer to a {@link io.github.greymagic27.win_method.types.WinCrypt.DATA_BLOB} structure where the function stores the decrypted data. When you have finished using the {@link io.github.greymagic27.win_method.types.WinCrypt.DATA_BLOB} structure, free its pbData member by calling the {@link Kernel32#LocalFree(HLOCAL)} function
    /// @return If the function succeeds, the function returns TRUE. If the function fails, it returns FALSE
    BOOL CryptUnprotectData(WinCrypt.DATA_BLOB pDataIn, LPWSTR ppszDataDescr, WinCrypt.DATA_BLOB pOptionalEntropy, PVOID pvReserved, DpApi.CRYPTPROTECT_PROMPTSTRUCT pPromptStruct, DWORD dwFlags, WinCrypt.DATA_BLOB pDataOut);
}
