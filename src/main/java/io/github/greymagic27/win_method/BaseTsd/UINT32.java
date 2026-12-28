package io.github.greymagic27.win_method.BaseTsd;

import org.jspecify.annotations.NonNull;

/// An unsigned {@link INT32}. The range is 0 through 4294967295 decimal
public class UINT32 extends INT32 {

    /// Creates a {@code INT32} from an {@code int} value
    ///
    /// @param value The value to store
    public UINT32(int value) {
        super(value);
    }

    /// @return Returns the value of {@link #intValue()} as a string
    @Override
    public @NonNull String toString() {
        return Integer.toUnsignedString(intValue());
    }
}
