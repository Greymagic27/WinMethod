package io.github.greymagic27.win_method.ShellApi;

import io.github.greymagic27.win_method.WinNT.HANDLE;
import java.lang.foreign.MemorySegment;

/// A {@link HANDLE} to an internal drop structure
public class HDROP extends HANDLE {

    /// Creates an {@code HDROP} from a memory segment
    ///
    /// @param segment The memory segment containing the internal drop structure
    public HDROP(MemorySegment segment) {
        super(segment);
    }

    /// Creates an {@code HDROP} from a memory address
    ///
    /// @param address The native memory address of the internal drop structure
    public HDROP(long address) {
        super(address);
    }
}
