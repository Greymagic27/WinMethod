package io.github.greymagic27.win_method.BaseTsd;

import org.jspecify.annotations.NonNull;

/// An unsigned {@link LONG_PTR}
public class ULONG_PTR extends LONG_PTR {

    /// Creates a {@code ULONG_PTR} from a {@code long} value
    ///
    /// @param value The value to store
    public ULONG_PTR(long value) {
        super(value);
    }

    /// @return Returns the value of {@link #longValue()} as a string
    @Override
    public @NonNull String toString() {
        return Long.toUnsignedString(longValue());
    }
}