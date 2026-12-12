package io.github.greymagic27.win_method.platform;

import io.github.greymagic27.win_method.Library;
import io.github.greymagic27.win_method.ShellApi.HDROP;
import io.github.greymagic27.win_method.WinDef.BOOL;
import io.github.greymagic27.win_method.WinDef.HWND;
import io.github.greymagic27.win_method.WinDef.UINT;
import io.github.greymagic27.win_method.WinNT.LPWSTR;

/// Interface for Shell32.dll
public interface Shell32 extends Library {

    /// The instance
    Shell32 INSTANCE = Library.load(Shell32.class);

    /// Retrieves the names of dropped files that result from a successful drag-and-drop operation
    ///
    /// @param hDrop    Identifier of the structure that contains the file names of the dropped files
    /// @param iFile    Index of the file to query. If the value of this parameter is {@code 0xFFFFFFFF}, DragQueryFile returns a count of the files dropped. If the value of this parameter is between zero and the total number of files dropped, DragQueryFile copies the file name with the corresponding value to the buffer pointed to by the lpszFile parameter
    /// @param lpszFile The address of a buffer that receives the file name of a dropped file when the function returns. This file name is a null-terminated string. If this parameter is NULL, DragQueryFile returns the required size, in characters, of this buffer
    /// @param cch      The size, in characters, of the lpszFile buffer
    /// @return A nonzero value indicates a successful call. A zero value indicates an unsuccessful call
    UINT DragQueryFileW(HDROP hDrop, UINT iFile, LPWSTR lpszFile, UINT cch);

    /// Registers whether a window accepts dropped files
    ///
    /// @param hWnd    The identifier of the window that is registering whether it will accept dropped files
    /// @param fAccept A value that indicates if the window identified by the hWnd parameter accepts dropped files. This value is TRUE to accept dropped files or FALSE to discontinue accepting dropped files
    void DragAcceptFiles(HWND hWnd, BOOL fAccept);

    /// Releases memory that the system allocated for use in transferring file names to the application
    ///
    /// @param hDrop Identifier of the structure that describes dropped files. This handle is retrieved from the wParam parameter of the {@link io.github.greymagic27.win_method.types.WinUser#WM_DROPFILES} message
    void DragFinish(HDROP hDrop);
}
