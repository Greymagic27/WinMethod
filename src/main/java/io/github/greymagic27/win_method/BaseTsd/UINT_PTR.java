package io.github.greymagic27.win_method.BaseTsd;

import org.jspecify.annotations.NonNull;

/// An unsigned {@link INT_PTR}
public class UINT_PTR extends INT_PTR {

    /// @param value A {@link Long} value
    public UINT_PTR(long value) {
        super(value);
    }

    /// @return Returns the value of {@link #longValue()} as a string
    @Override
    public @NonNull String toString() {
        return Long.toUnsignedString(longValue());
    }
}
