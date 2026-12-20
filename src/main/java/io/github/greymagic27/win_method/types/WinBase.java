package io.github.greymagic27.win_method.types;

import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.WinDef.BOOL;
import io.github.greymagic27.win_method.WinDef.HGLOBAL;
import io.github.greymagic27.win_method.WinDef.LPVOID;
import io.github.greymagic27.win_method.WinNT.LPCWSTR;
import io.github.greymagic27.win_method.WinNT.LPWSTR;

/// Values defined in winbase.h
public interface WinBase {

    /// If this flag is set, a child process created with the bInheritHandles parameter of {@link io.github.greymagic27.win_method.platform.Kernel32#CreateProcessW(LPCWSTR, LPWSTR, MinWinBase.SECURITY_ATTRIBUTES, MinWinBase.SECURITY_ATTRIBUTES, BOOL, DWORD, LPVOID, LPCWSTR, ProcessThreadsApi.STARTUPINFOW, ProcessThreadsApi.PROCESS_INFORMATION)} set to TRUE will inherit the object handle
    int HANDLE_FLAG_INHERIT = 0x00000001;
    /// The state of the specified object is signalled
    int WAIT_OBJECT_0 = 0x00000000;
    /// The hStdInput, hStdOutput, and hStdError members contain additional information
    int STARTF_USESTDHANDLES = 0x00000100;
    /// The process is a console application that is being run without a console window. Therefore, the console handle for the application is not set
    int CREATE_NO_WINDOW = 0x08000000;
    /// Infinite timeout
    int INFINITE = 0xffffffff;
    /// Combines GMEM_MOVEABLE and GMEM_ZEROINIT
    int GHND = 0x0042;
    /// Allocates movable memory. Memory blocks are never moved in physical memory, but they can be moved within the default heap.
    /// The return value is a handle to the memory object. To translate the handle into a pointer, use the {@link io.github.greymagic27.win_method.platform.Kernel32#GlobalLock(HGLOBAL)} function
    /// This value cannot be combined with {@link #GMEM_FIXED}
    int GMEM_MOVEABLE = 0x0002;
    /// Allocates fixed memory. The return value is a pointer
    int GMEM_FIXED = 0x0000;
    /// Allocates fixed memory. The return value is a pointer to the memory object
    int LMEM_FIXED = 0x0000;
}
