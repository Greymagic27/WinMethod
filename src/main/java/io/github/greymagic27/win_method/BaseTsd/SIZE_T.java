package io.github.greymagic27.win_method.BaseTsd;

/// The maximum number of bytes to which a pointer can point. Use for a count that must span the full range of a pointer
public class SIZE_T extends ULONG_PTR {

    /// Creates a {@code ULONG_PTR} from a {@code long} value
    ///
    /// @param value The value to store
    public SIZE_T(long value) {
        super(value);
    }
}
