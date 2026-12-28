package io.github.greymagic27.win_method.BaseTsd;

import io.github.greymagic27.win_method.Pointer;
import java.lang.foreign.MemorySegment;
import org.jspecify.annotations.NonNull;

/// A {@link Pointer} to a {@link UINT32}
public class PUINT32 extends Pointer {

    /// Creates a pointer from a memory segment
    ///
    /// @param segment The memory segment to wrap
    public PUINT32(MemorySegment segment) {
        super(segment);
    }

    /// Creates a pointer from an existing {@link Pointer}
    ///
    /// @param pointer The pointer to wrap
    public PUINT32(@NonNull Pointer pointer) {
        super(pointer.segment);
    }
}
