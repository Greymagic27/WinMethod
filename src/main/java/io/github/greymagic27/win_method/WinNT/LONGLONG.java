package io.github.greymagic27.win_method.WinNT;

import org.jspecify.annotations.NonNull;

/// A 64-bit signed integer. The range is -9223372036854775808 through 9223372036854775807 decimal
public class LONGLONG {

    private final long value;

    /// @param value A {@link Long} value
    public LONGLONG(long value) {
        this.value = value;
    }

    /// Returns the long value
    public long longValue() {
        return value;
    }

    /// @return Returns the value of {@link #longValue()} as a string
    @Override
    public @NonNull String toString() {
        return String.valueOf(longValue());
    }
}
