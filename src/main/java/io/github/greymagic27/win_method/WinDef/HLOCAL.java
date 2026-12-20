package io.github.greymagic27.win_method.WinDef;

import io.github.greymagic27.win_method.WinNT.HANDLE;
import java.lang.foreign.MemorySegment;

/// A {@link HANDLE} to a local memory block
public class HLOCAL extends HANDLE {

    /// Creates an {@code HLOCAL} from a memory segment
    ///
    /// @param segment The memory segment representing the local memory handle
    public HLOCAL(MemorySegment segment) {
        super(segment);
    }

    /// Creates an {@code HLOCAL} from a raw memory address
    ///
    /// @param address The native address of the local memory handle
    public HLOCAL(long address) {
        super(address);
    }
}
