package io.github.greymagic27.win_method.WinDef;

import io.github.greymagic27.win_method.WinNT.HANDLE;
import java.lang.foreign.MemorySegment;

/// A {@link HANDLE} to a global memory block
public class HGLOBAL extends HANDLE {

    /// Creates an {@code HGLOBAL} from a memory segment
    ///
    /// @param segment The memory segment representing the global memory handle
    public HGLOBAL(MemorySegment segment) {
        super(segment);
    }

    /// Creates an {@code HGLOBAL} from a raw memory address
    ///
    /// @param address The native address of the global memory handle
    public HGLOBAL(long address) {
        super(address);
    }
}