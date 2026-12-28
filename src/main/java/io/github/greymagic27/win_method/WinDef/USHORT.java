package io.github.greymagic27.win_method.WinDef;

import io.github.greymagic27.win_method.WinNT.SHORT;
import org.jspecify.annotations.NonNull;

/// An unsigned {@link SHORT}. The range is 0 through 65535 decimal.
public class USHORT extends SHORT {

    /// @param value A {@link Short value}
    public USHORT(short value) {
        super(value);
    }

    /// @return Returns the value of {@link #shortValue()} as a string
    @Override
    public @NonNull String toString() {
        return String.valueOf(Short.toUnsignedInt(shortValue()));
    }
}
