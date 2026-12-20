package io.github.greymagic27.win_method.types;

import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.Pointer;
import io.github.greymagic27.win_method.Structure;

/// Values defined in wincrypt.h
public interface WinCrypt {

    /// The CRYPT_INTEGER_BLOB structure contains an arbitrary array of bytes
    @Structure.AutoFieldOrder
    class DATA_BLOB extends Structure {
        /// A DWORD variable that contains the count, in bytes, of data
        public DWORD cbData;
        /// A pointer to the data buffer
        public Pointer pbData;
    }
}
