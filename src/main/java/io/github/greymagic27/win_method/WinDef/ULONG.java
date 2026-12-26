package io.github.greymagic27.win_method.WinDef;

import io.github.greymagic27.win_method.WinNT.LONG;

/// An unsigned {@link LONG}. The range is 0 through 4294967295 decimal
public class ULONG extends LONG {

    /// Creates a {@code ULONG} from an {@code int} value
    ///
    /// @param value The value to store
    public ULONG(int value) {
        super(value);
    }
}
