package io.github.greymagic27.win_method.platform;

import io.github.greymagic27.win_method.BaseTsd.LONG_PTR;
import io.github.greymagic27.win_method.BaseTsd.UINT_PTR;
import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.Library;
import io.github.greymagic27.win_method.WinDef.ATOM;
import io.github.greymagic27.win_method.WinDef.BOOL;
import io.github.greymagic27.win_method.WinDef.HBRUSH;
import io.github.greymagic27.win_method.WinDef.HDC;
import io.github.greymagic27.win_method.WinDef.HINSTANCE;
import io.github.greymagic27.win_method.WinDef.HMENU;
import io.github.greymagic27.win_method.WinDef.HWND;
import io.github.greymagic27.win_method.WinDef.LPARAM;
import io.github.greymagic27.win_method.WinDef.LPVOID;
import io.github.greymagic27.win_method.WinDef.LRESULT;
import io.github.greymagic27.win_method.WinDef.UINT;
import io.github.greymagic27.win_method.WinDef.WPARAM;
import io.github.greymagic27.win_method.WinNT.HANDLE;
import io.github.greymagic27.win_method.WinNT.LPCWSTR;
import io.github.greymagic27.win_method.WinNT.LPWSTR;
import io.github.greymagic27.win_method.WinNT.SHORT;
import io.github.greymagic27.win_method.types.WinDef;
import io.github.greymagic27.win_method.types.WinUser;

/// Interface for User32.dll
public interface User32 extends Library {
    /// The instance
    User32 INSTANCE = Library.load(User32.class);

    /// Registers a window class for subsequent use in calls to the {@link #CreateWindowExW(DWORD, LPCWSTR, LPCWSTR, DWORD, int, int, int, int, HWND, HMENU, HINSTANCE, LPVOID)} function.
    ///
    /// @param unnamedParam1 A {@link io.github.greymagic27.win_method.Pointer} to a {@link WinUser.WNDCLASSEXW} structure
    /// @return Return value is a class atom that uniquely identifies the class being registered. If the function fails, the return value is zero
    ATOM RegisterClassExW(WinUser.WNDCLASSEXW unnamedParam1);

    /// Destroys the specified window. The function sends WM_DESTROY and WM_NCDESTROY messages to the window to deactivate and remove keyboard focus
    ///
    /// @param hWnd A handle to the window to be destroyed
    /// @return Return value is nonzero. If the function fails, the return value is zero
    BOOL DestroyWindow(HWND hWnd);

    /// Dispatches a message to a window procedure
    ///
    /// @param msg Pointer to a structure that contains the message
    /// @return Specifies the value returned by the window procedure
    BOOL DispatchMessageW(WinUser.MSG msg);

    /// Retrieves the dimensions of the bounding rectangle of the specified window. These are relative to the upper-left corner of the screen
    ///
    /// @param hWnd   A  {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the window
    /// @param lpRect Pointer to a {@link WinDef.RECT} structure
    /// @return Return value is nonzero. If the function fails, the return value is zero
    BOOL GetWindowRect(HWND hWnd, WinDef.RECT lpRect);

    /// Retrieves the coordinates of the window's client area
    ///
    /// @param hWnd   A {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the window whose client coordinates are to be retrieved
    /// @param lpRect A {@link io.github.greymagic27.win_method.Pointer} to a {@link WinDef.RECT} structure that retrieves the client coordinates
    /// @return Return value is nonzero. If the function fails, the return value is zero
    BOOL GetClientRect(HWND hWnd, WinDef.RECT lpRect);

    /// Adds a rectangle to the specified window's update region. The update region is the portion of the client that must be redrawn
    ///
    /// @param hWnd   A {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the window whose update region has changed
    /// @param lpRect A {@link io.github.greymagic27.win_method.Pointer} to a {@link WinDef.RECT} structure that contains the client coordinates of the rectangle to be added to the update region
    /// @param bErase Specifies whether the background within the update region is to be erased when the update region is processed
    /// @return If the function succeeds, the return value is nonzero. If the function fails, the return value is zero
    BOOL InvalidateRect(HWND hWnd, WinDef.RECT lpRect, BOOL bErase);

    /// Sets the specified window's show state
    ///
    /// @param hWnd     Handle to the window
    /// @param nCmdShow Controls how the window is to be shown
    /// @return If previously visible, returns nonzero. If previously hidden, returns zero
    BOOL ShowWindow(HWND hWnd, int nCmdShow);

    /// Changes the size, position and Z order of a child, pop-up or top-level window
    ///
    /// @param hWnd            Handle to the window
    /// @param hWndInsertAfter Handle to the window to precede the positioned window in the Z order
    /// @param X               New position of the left side of the window, in client coordinates
    /// @param Y               New position of the top of the window, in client coordinates
    /// @param cx              The new width of the window, in pixels
    /// @param cy              The new height of the window, in pixels
    /// @param uFlags          The window sizing and positioning flags. These can be a combination of SWP flags
    /// @return Return value is nonzero. If the function fails, the return value is zero
    BOOL SetWindowPos(HWND hWnd, HWND hWndInsertAfter, int X, int Y, int cx, int cy, UINT uFlags);

    /// Translates virtual-key messages into character messages. These are posted to the calling thread's message queue, to be read the next time the thread calls {@link #GetMessageW(WinUser.MSG, HWND, UINT, UINT)} or {@link #PeekMessageW(WinUser.MSG, HWND, UINT, UINT, UINT)} functions
    ///
    /// @param msg Pointer to a {@link WinUser.MSG} structure that contains message information
    /// @return If the message is translated, the return value is nonzero. If not translated, the return value is zero
    BOOL TranslateMessage(WinUser.MSG msg);

    /// Updates the client area of the specified window by sending a WM_PAINT message to the window if the window's update region is not empty
    ///
    /// @param hWnd Handle to the window to be updated
    /// @return if the function succeeds, the return value is nonzero. If the function fails, the return value is zero
    BOOL UpdateWindow(HWND hWnd);

    /// Places a message in the message queue associated with the thread that created the window, and returns without waiting for the thread to process the message
    ///
    /// @param hWnd   A {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the window whose procedure is to receive the message
    /// @param Msg    The message to be posted
    /// @param wParam Additional message-specific information
    /// @param lParam Additional message-specific information
    /// @return If the function succeeds, the return value is nonzero. If the function fails, the return value is zero
    BOOL PostMessageW(HWND hWnd, UINT Msg, WPARAM wParam, LPARAM lParam);

    /// Retrieves a message from the calling thread's message queue
    ///
    /// @param lpMsg         Pointer to a {@link WinUser.MSG} structure that receives message information
    /// @param hWnd          Handle to the window whose messages are to be retrieved. The window must belong to the current thread
    /// @param wMsgFilterMin Integer value of the lowest message value to be retrieved. Use WM_KEYFIRST to specify first keyboard message or WM_MOUSEFIRST to specify first mouse message
    /// @param wMsgFilterMax Integer value of the highest message value to be retrieved. Use WM_KEYLAST to specify last keyboard message or WM_MOUSELAST to specify last mouse message
    /// @return If the function retrieves a message other than WM_QUIT, the return value is nonzero. If the function retrieves WM_QUT, the return value is zero. If there is an error, the return value is -1
    BOOL GetMessageW(WinUser.MSG lpMsg, HWND hWnd, UINT wMsgFilterMin, UINT wMsgFilterMax);

    /// Changes the positon and dimensions of the specified window
    /// Top-level windows are relative to the upper-left corner of the screen
    /// Children windows are relative to the upper-left corner of the parent window's client area
    ///
    /// @param hWnd     A {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the window
    /// @param X        The new positon of the left side of the window
    /// @param Y        The new position of the top of the window
    /// @param nWidth   The new width of the window
    /// @param nHeight  The new height of the window
    /// @param bRepaint Indicates whether the window is to be repainted. If **TRUE** the window receives a message. If **FALSE** no repainting occurs
    /// @return If the function succeeds, the return value is nonzero. If the function fails, the return value is zero
    BOOL MoveWindow(HWND hWnd, int X, int Y, int nWidth, int nHeight, BOOL bRepaint);

    /// Appends a new item to the end of the specified menu bar, drop-down menu, submenu or shortcut menu
    ///
    /// @param hMenu      A {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the menu bar, drop-down menu, submenu or shortcut menu to be changed
    /// @param uFlags     Controls the appearance and behaviour of the new menu item. This can be a combination of [the following values](https://learn.microsoft.com/en-us/windows/win32/api/winuser/nf-winuser-appendmenuw)
    /// @param uIDNewItem The identifier of the new menu item or, if the uFlags parameter is set to MF_POPUP, a handle to the drop-down menu or submenu
    /// @param lpNewItem  The content of the new menu item. The interpretation depends on whether the uFlags parameter includes [the following values](https://learn.microsoft.com/en-us/windows/win32/api/winuser/nf-winuser-appendmenuw)
    /// @return If the function succeeds, the return value is nonzero. If the function fails, the return value is zero
    BOOL AppendMenuW(HMENU hMenu, UINT uFlags, UINT_PTR uIDNewItem, LPCWSTR lpNewItem);

    /// Assigns a new menu to the specified window
    ///
    /// @param hWnd  A {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the window to which the menu is to be assigned
    /// @param hMenu A {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the new menu. If NULL, the window's current menu is removed
    /// @return If the function succeeds, the return value is nonzero. If the function fails, the return value is zero
    BOOL SetMenu(HWND hWnd, HMENU hMenu);

    /// Destroys the specified menu and frees and memory that the menu occupies
    ///
    /// @param hMenu A {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the menu to be destroyed
    /// @return If the function succeeds, the return value is nonzero. If the function fails, the return value is zero
    BOOL DestroyMenu(HMENU hMenu);

    /// Changes the text of the specified window's title bar
    ///
    /// @param hWnd     A {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the window or control whose text is to be changed
    /// @param lpString The new title or control text
    /// @return If the function succeeds, the return value is nonzero. If the function fails, the return value is zero
    BOOL SetWindowTextW(HWND hWnd, LPCWSTR lpString);

    /// Marks the end of painting in the specified window
    ///
    /// @param hWnd    {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the window that has been repainted
    /// @param lpPaint {@link io.github.greymagic27.win_method.Pointer} to a {@link WinUser.PAINTSTRUCT} structure that contains the painting information retrieved by {@link #BeginPaint(HWND, WinUser.PAINTSTRUCT)}
    /// @return The return value is always nonzero
    BOOL EndPaint(HWND hWnd, WinUser.PAINTSTRUCT lpPaint);

    /// Redraws the menu bar of the specified window
    ///
    /// @param hWnd A {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the window whose menu bar is to be redrawn
    /// @return If the function succeeds, the return value is nonzero. If the function fails, the return value is zero
    BOOL DrawMenuBar(HWND hWnd);

    /// Enables or disables mouse and keyboard input to the specified window or control
    ///
    /// @param hWnd    A {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the window to be enabled or disabled
    /// @param bEnable Indicates whether to enable or disable the window. If this parameter is TRUE (1), the window is enabled. If the parameter is FALSE (0), the window is disabled
    /// @return If the window was previously disabled, the return value is nonzero. If the window was not previously disabled, the return value is zero
    BOOL EnableWindow(HWND hWnd, BOOL bEnable);

    /// Displays a shortcut menu at the specified location and tracks the selection of items on the menu. The shortcut menu can appear anywhere on the screen
    ///
    /// @param hMenu     A {@link HANDLE} to the shortcut menu to be displayed
    /// @param uFlags    Flags to specify function options. More information can be found [here](https://learn.microsoft.com/en-us/windows/win32/api/winuser/nf-winuser-trackpopupmenu)
    /// @param x         The horizontal location of the shortcut menu, in screen coordinates
    /// @param y         The vertical location of the shortcut menu, in screen coordinates
    /// @param nReserved Reserved; must be zero
    /// @param hWnd      A {@link HANDLE} to the window that owns the shortcut menu
    /// @param prcRect   Ignored
    /// @return If you specify TPM_RETURNCMD in the uFlags parameter, the return value is the menu-item identifier of the item that the user selected. If the user cancels the menu without making a selection, or if an error occurs, the return value is zero. If you do not specify TPM_RETURNCMD in the uFlags parameter, the return value is nonzero if the function succeeds and zero if it fails.
    BOOL TrackPopupMenu(HMENU hMenu, UINT uFlags, int x, int y, int nReserved, HWND hWnd, WinDef.RECT prcRect);

    /// Destroys the specified timer
    ///
    /// @param hWnd     A handle to the window associated with the specified timer
    /// @param uIDEvent The timer to be destroyed. If the window handle passed to {@link User32#SetTimer(HWND, UINT_PTR, UINT, WinUser.TIMERPROC)} is valid, this parameter must be the same as the nIDEvent
    /// @return If the function succeeds, the return value is nonzero. If the function fails, the return value is zero
    BOOL KillTimer(HWND hWnd, UINT_PTR uIDEvent);

    /// Dispatches incoming nonqueued messages, checks the thread message queue for a posted message, and retrieves the message (if any exist)
    ///
    /// @param lpMsg         A {@link io.github.greymagic27.win_method.Pointer} to an {@link io.github.greymagic27.win_method.types.WinUser.MSG} structure that receives message information
    /// @param hWnd          A {@link HANDLE} to the window whose messages are to be retrieved. The window must belong to the current thread
    /// @param wMsgFilterMin The value of the first message in the range of messages to be examined. Use WM_KEYFIRST (0x0100) to specify the first keyboard message or WM_MOUSEFIRST (0x0200) to specify the first mouse message
    /// @param wMsgFilterMax The value of the last message in the range of messages to be examined. Use WM_KEYLAST to specify the last keyboard message or WM_MOUSELAST to specify the last mouse message
    /// @param wRemoveMsg    Specifies how messages are to be handled. This parameter can be one or more of the [following values](https://learn.microsoft.com/en-us/windows/win32/api/winuser/nf-winuser-peekmessagew)
    /// @return If a message is available, the return value is nonzero. If no messages are available, the return value is zero
    BOOL PeekMessageW(WinUser.MSG lpMsg, HWND hWnd, UINT wMsgFilterMin, UINT wMsgFilterMax, UINT wRemoveMsg);

    /// Releases the mouse capture from a window in the current thread and restores normal mouse input processing
    ///
    /// @return If the function succeeds, the return value is nonzero. If the function fails, the return value is zero
    BOOL ReleaseCapture();

    /// Deletes an item from the specified menu. If the menu item opens a menu or submenu, this function destroys the handle to the menu or submenu and frees the memory used by the menu or submenu
    ///
    /// @param hMenu     A handle to the menu to be changed
    /// @param uPosition The menu item to be deleted, as determined by the uFlags parameter
    /// @param uFlags    Indicates how the uPosition parameter is interpreted. This parameter must be one of [the following values](https://learn.microsoft.com/en-gb/windows/win32/api/winuser/nf-winuser-deletemenu)
    /// @return If the function succeeds, the return value is nonzero. If the function fails, the return value is zero
    BOOL DeleteMenu(HMENU hMenu, UINT uPosition, UINT uFlags);

    /// Checks a specified menu item and makes it a radio item. At the same time, the function clears all other menu items in the associated group and clears the radio-item type flag for those items
    ///
    /// @param hmenu A handle to the menu that contains the group of menu items
    /// @param first The identifier or position of the first menu item in the group
    /// @param last  The identifier or position of the last menu item in the group
    /// @param check The identifier or position of the menu item to check
    /// @param flags Indicates the meaning of idFirst, idLast, and idCheck. If this parameter is {@link WinUser#MF_BYCOMMAND}, the other parameters specify menu item identifiers. If it is {@link WinUser#MF_BYPOSITION}, the other parameters specify the menu item positions
    /// @return If the function succeeds, the return value is nonzero. If the function fails, the return value is zero
    BOOL CheckMenuRadioItem(HMENU hmenu, UINT first, UINT last, UINT check, UINT flags);

    /// Opens the clipboard for examination and prevents other applications from modifying the clipboard content
    ///
    /// @param hWndNewOwner A handle to the window to be associated with the open clipboard. If this parameter is NULL, the open clipboard is associated with the current task
    /// @return If the function succeeds, the return value is nonzero. If the function fails, the return value is zero
    BOOL OpenClipboard(HWND hWndNewOwner);

    /// Closes the clipboard
    ///
    /// @return If the function succeeds, the return value is nonzero. If the function fails, the return value is zero
    BOOL CloseClipboard();

    /// Empties the clipboard and frees handles to data in the clipboard. The function then assigns ownership of the clipboard to the window that currently has the clipboard open
    ///
    /// @return If the function succeeds, the return value is nonzero. If the function fails, the return value is zero
    BOOL EmptyClipboard();

    /// Retrieves the specified system metric or system configuration setting
    ///
    /// @param nIndex System metric or configuration setting to be retrieved
    /// @return If the function succeeds, the return value is the requested system metric or configuration setting. If the function fails, the return value is 0
    int GetSystemMetrics(int nIndex);

    /// Displays a modal dialogue box that contains a system icon, set of buttons, and a brief application-specific message
    ///
    /// @param hWnd      A {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the owner window of the message box to be created. If NULL, the message box has no owner window
    /// @param lpText    The message to be displayed. Multiple lines can be displayed by separating the lines using a carriage return and/or linefeed character between each line
    /// @param lpCaption The dialogue box title. If NULL, this defaults to Error
    /// @param uType     The contents and behaviour of the dialogue box. This can be a combination of flags from the [following groups](https://learn.microsoft.com/en-us/windows/win32/api/winuser/nf-winuser-messageboxw)
    /// @return If the message box has a cancel button, the function returns IDCANCEL. If an MB_OK button is displayed, the return value will be IDOK
    int MessageBoxW(HWND hWnd, LPCWSTR lpText, LPCWSTR lpCaption, UINT uType);

    /// Fills a rectangle by using the specified brush. This function includes the left and top borders, but excludes the right and bottom borders of the rectangle
    ///
    /// @param hdc  A {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the device context
    /// @param lprc A {@link io.github.greymagic27.win_method.Pointer} to a {@link WinDef.RECT} structure that contains the logical coordinates of the rectangle to be filled
    /// @param hbr  A {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the brush used to fill the rectangle
    /// @return If the function succeeds, the return value is nonzero. If the function fails, the return value is zero
    int FillRect(HDC hdc, WinDef.RECT lprc, HBRUSH hbr);

    /// Releases a device context (DC), freeing it for use by other applications
    ///
    /// @param hWnd A {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the window whose DC is to be released
    /// @param hdc  A {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the DC to be released
    /// @return The return value indicates whether the DC was released. If the DC was released, the return value is 1. If the DC was not released, the return value is zero
    int ReleaseDC(HWND hWnd, HDC hdc);

    /// Copies the text of the specified window's title bar (if it has one) into a buffer
    ///
    /// @param hWnd      A {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the window or control containing the text
    /// @param lpString  The buffer that will receive the text. If the string is as long or longer than the buffer, the string is truncated and terminated with a null character
    /// @param nMaxCount The maximum number of characters to copy to the buffer, including the null character. If the text exceeds this limit, the text is truncated
    /// @return If the function succeeds, the return value is the length, in characters, of the copied string, not including the terminating null character
    int GetWindowTextW(HWND hWnd, LPWSTR lpString, int nMaxCount);

    /// Retrieves the length, in characters, of the specified window's title bar text (if the window has a title bar)
    ///
    /// @param hWnd A {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the window or control
    /// @return If the function succeeds, the return value is the length, in characters, of the text. If the window has no text, the return value is zero
    int GetWindowTextLengthW(HWND hWnd);

    /// Determines the number of items in the specified menu
    ///
    /// @param hMenu A handle to the menu to be examined
    /// @return If the function succeeds, the return value specifies the number of items in the menu. If the function fails, the return value is -1
    int GetMenuItemCount(HMENU hMenu);

    /// Calls the default window procedure to provide default processing for any window messages that an application does not process
    ///
    /// @param hWnd   Handle to the window procedure that received the message
    /// @param Msg    The message
    /// @param wParam Additional message information. The content of this depends on the value of the Msg parameter
    /// @param lParam Additional message information. The content of this depends on the value of the Msg parameter
    /// @return Return value is the result of the message processing and depends on the message
    LRESULT DefWindowProcW(HWND hWnd, UINT Msg, WPARAM wParam, LPARAM lParam);

    /// Sends the specified message to a window or windows
    ///
    /// @param hWnd   A {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the window whose window procedure will receive the message
    /// @param Msg    The message to be sent
    /// @param wParam Additional message-specific information
    /// @param lParam Additional message-specific information
    /// @return The return value specifies the result of the message processing; it depends on the message sent
    LRESULT SendMessageW(HWND hWnd, UINT Msg, WPARAM wParam, LPARAM lParam);

    /// Creates an overlapped, pop-up or child window with an extended window style
    ///
    /// @param dwExStyle    The <a href="https://learn.microsoft.com/en-us/windows/desktop/winmsg/extended-window-styles">extended window style</a> of the window
    /// @param lpClassName  A null-terminated string or class atom
    /// @param lpWindowName The window name. This will be displayed in the title bar if the window title specifies a title bar
    /// @param dwStyle      The style of the window being created. This can be a combination of <a href="https://learn.microsoft.com/en-us/windows/win32/winmsg/window-styles">window style values</a> and <a href="https://learn.microsoft.com/en-us/windows/win32/api/winuser/nf-winuser-createwindowexw#remarks">control styles</a>
    /// @param X            The initial horizontal position of the window
    /// @param Y            The initial vertical position of the window
    /// @param nWidth       The width, in device units, of the window
    /// @param nHeight      The height, in device units, of the window
    /// @param hWndParent   A handle to the parent or owner window of the window being created
    /// @param hMenu        A handle to a menu or child-window identifier depending on window style
    /// @param hInstance    A handle to the instance of the module to be associated with the window
    /// @param lpParam      Pointer to a value to be passed to the window through the CREATESTRUCT structure pointed to by the lParam param of the WM_CREATE message
    /// @return If the function succeeds, the return value is a handle to the new window. If the function fails, the return value is NULL
    HWND CreateWindowExW(DWORD dwExStyle, LPCWSTR lpClassName, LPCWSTR lpWindowName, DWORD dwStyle, int X, int Y, int nWidth, int nHeight, HWND hWndParent, HMENU hMenu, HINSTANCE hInstance, LPVOID lpParam);

    /// Sets the keyboard focus to the specified window. The window must be attached to the calling thread's message queue
    ///
    /// @param hWnd A {@link HANDLE} to the window that will receive the keyboard input. If NULL, keystrokes are ignored
    /// @return If the function succeeds, the return value is the handle to the window that previously had the keyboard focus. If the hWnd parameter is invalid or the window is not attached to the calling thread's message queue, the return value is NULL
    HWND SetFocus(HWND hWnd);

    /// Retrieves a handle to the top-level window whose class name and window name match the specified strings. This function does not search child windows. This function does not perform a case-sensitive search
    ///
    /// @param lpClassName  The class name or a class atom created by a previous call to the RegisterClass or {@link #RegisterClassExW(WinUser.WNDCLASSEXW)} function
    /// @param lpWindowName The window name (the window's title). If this parameter is NULL, all window names match
    /// @return If the function succeeds, the return value is a handle to the window that has the specified class name and window name. If the function fails, the return value is NULL
    HWND FindWindowW(LPCWSTR lpClassName, LPCWSTR lpWindowName);

    /// Sets the mouse capture to the specified window belonging to the current thread
    ///
    /// @param hWnd A handle to the window in the current thread that is to capture the mouse
    /// @return The return value is a handle to the window that had previously captured the mouse. If there is no such window, the return value is NULL
    HWND SetCapture(HWND hWnd);

    /// Creates a menu. This is initially empty but can be filled with menu items by using the [InsertMenuItem](https://learn.microsoft.com/en-us/windows/desktop/api/winuser/nf-winuser-insertmenuitemw), {@link #AppendMenuW(HMENU, UINT, UINT_PTR, LPCWSTR)} and [InsertMenu](https://learn.microsoft.com/en-us/windows/desktop/api/winuser/nf-winuser-insertmenuw) functions
    ///
    /// @return If the function succeeds, the return value is a {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the newly created menu. If the function fails, the return value is NULL
    HMENU CreateMenu();

    /// Creates a drop-down menu, submenu or shortcut menu. This is initially empty but can be filled with menu items by using the [InsertMenuItem](https://learn.microsoft.com/en-us/windows/desktop/api/winuser/nf-winuser-insertmenuitemw), {@link #AppendMenuW(HMENU, UINT, UINT_PTR, LPCWSTR)} and [InsertMenu](https://learn.microsoft.com/en-us/windows/desktop/api/winuser/nf-winuser-insertmenuw) functions
    ///
    /// @return If the function succeeds, the return value is a {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the newly created menu. If the function fails, the return value is NULL
    HMENU CreatePopupMenu();

    /// Retrieves a handle to the menu assigned to the specified window
    ///
    /// @param hwnd A handle to the window whose menu handle is to be retrieved
    /// @return The return value is a handle to the menu. If the specified window has no menu, the return value is NULL. If the window is a child window, the return value is undefined
    HMENU GetMenu(HWND hwnd);

    /// Retrieves a handle to the drop-down menu or submenu activated by the specified menu item
    ///
    /// @param hMenu A handle to the menu
    /// @param nPos  The zero-based relative position in the specified menu of an item that activates a drop-down menu or submenu
    /// @return If the function succeeds, the return value is a handle to the drop-down menu or submenu activated by the menu item. If the menu item does not activate a drop-down menu or submenu, the return value is NULL
    HMENU GetSubMenu(HMENU hMenu, int nPos);

    /// Retrieves the status of the specified key
    ///
    /// @param nVirtKey A virtual key
    /// @return Specifies the status of the specified virtual key
    SHORT GetKeyState(int nVirtKey);

    /// Prepares the specified window for painting and fills a {@link WinUser.PAINTSTRUCT} structure with information about the painting
    ///
    /// @param hWnd    {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the window to be repainted
    /// @param lpPaint {@link io.github.greymagic27.win_method.Pointer} to the {@link WinUser.PAINTSTRUCT} structure that will receive painting information
    /// @return If the function succeeds, the return value is the handle to a display device context for the specified window. If the function fails, the return value is NULL
    HDC BeginPaint(HWND hWnd, WinUser.PAINTSTRUCT lpPaint);

    /// Retries a {@link io.github.greymagic27.win_method.WinNT.HANDLE} to a device context for the client area of a specific window or for the entire screen
    ///
    /// @param hWnd A {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the window whose DC is to be retried. If NULL, the function retries the DC for the entire screen
    /// @return If the function succeeds, the return value is a {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the DC for the specified window's client area. If the function fails, the return value is NULL
    HDC GetDC(HWND hWnd);

    /// Retries a {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the specified window's parent or owner
    ///
    /// @param hWnd A {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the window whose parent window handle is to be retrieved
    /// @return If the window is a child window, the return value is a handle to the parent window. If the window is a top-level window with the WS_POPUP style, the return value is a handle to the owner window. If the function fails, the return value is NULL
    HWND GetParent(HWND hWnd);

    /// Loads an icon, cursor, animated cursor, or bitmap
    ///
    /// @param hInst  A {@link HANDLE} to the module of either a DLL or executable (.exe) that contains the image to be loaded
    /// @param name   The image to be loaded
    /// @param type   The type of image to be loaded. This can be one of [the following values](https://learn.microsoft.com/en-us/windows/win32/api/winuser/nf-winuser-loadimagew)
    /// @param cx     The width, in pixels, of the icon or cursor
    /// @param cy     The height, in pixels, of the icon or cursor
    /// @param fuLoad This parameter can be one or more of [the following values](https://learn.microsoft.com/en-us/windows/win32/api/winuser/nf-winuser-loadimagew)
    /// @return If the function succeeds, the return value is the handle of the newly loaded image. If the function fails, the return value is NULL
    HANDLE LoadImageW(HINSTANCE hInst, LPCWSTR name, UINT type, int cx, int cy, UINT fuLoad);

    /// Places data on the clipboard in a specified clipboard format. The window must be the current clipboard owner, and the application must have called the {@link User32#OpenClipboard(HWND)} function
    ///
    /// @param uFormat The clipboard format. This parameter can be a registered format or any of the standard clipboard formats
    /// @param hMem    A handle to the data in the specified format. This parameter can be NULL, indicating that the window provides data in the specified clipboard format (renders the format) upon request; this is known as delayed rendering
    /// @return If the function succeeds, the return value is the handle to the data. If the function fails, the return value is NULL
    HANDLE SetClipboardData(UINT uFormat, HANDLE hMem);

    /// Retrieves data from the clipboard in a specified format. The clipboard must have been opened previously
    ///
    /// @param uFormat A clipboard format. For a description of the standard clipboard formats, see [Standard Clipboard Formats](https://learn.microsoft.com/en-us/windows/desktop/dataxchg/clipboard-formats)
    /// @return If the function succeeds, the return value is the handle to a clipboard object in the specified format. If the function fails, the return value is NULL
    HANDLE GetClipboardData(UINT uFormat);

    /// Retrieves information about the specified window. The function also retrieves the value at a specified offset into the extra window memory
    ///
    /// @param hWnd   A {@link io.github.greymagic27.win_method.WinNT.HANDLE} to the window and, indirectly, the class to which the window belongs
    /// @param nIndex The zero-based offset to the value to be retrieved. Valid values are in the range zero through the number of bytes of extra window memory, minus the size of a {@link LONG_PTR}. To retrieve any other value, specify one of [the following values](https://learn.microsoft.com/en-us/windows/win32/api/winuser/nf-winuser-getwindowlongptrw).
    /// @return If the function succeeds, the return value is the requested value. If the function fails, the return value is zero
    LONG_PTR GetWindowLongPtrW(HWND hWnd, int nIndex);

    /// Creates a timer with the specified time-out value
    ///
    /// @param hWnd        A {@link HANDLE} to the window to be associated with the timer
    /// @param nIDEvent    A nonzero timer identifier. If the hWnd parameter is NULL, and the nIDEvent does not match an existing timer then it is ignored and a new timer ID is generated
    /// @param uElapse     The time-out value, in milliseconds
    /// @param lpTimerFunc A {@link io.github.greymagic27.win_method.Pointer} to the function to be notified when the time-out value elapses
    /// @return If the function succeeds and the hWnd parameter is NULL, the return value is an integer identifying the new time. If the function succeeds and the hWnd parameter is not NULL, then the return value is a nonzero integer.
    UINT_PTR SetTimer(HWND hWnd, UINT_PTR nIDEvent, UINT uElapse, WinUser.TIMERPROC lpTimerFunc);

    /// Retrieves the menu flags associated with the specified menu item. If the menu item opens a submenu, this function also returns the number of items in the submenu
    ///
    /// @param hMenu  A handle to the menu that contains the menu item whose flags are to be retrieved
    /// @param uId    The menu item for which the menu flags are to be retrieved, as determined by the uFlags parameter
    /// @param uFlags Indicates how the uId parameter is interpreted. This parameter can be either {@link WinUser#MF_BYCOMMAND} or {@link WinUser#MF_BYPOSITION}
    /// @return If the specified item does not exist, the return value is -1. If the menu item opens a submenu, the low-order byte of the return value contains the menu flags associated with the item, and the high-order byte contains the number of items in the submenu opened by the item. Otherwise, the return value is a mask (Bitwise OR) of the menu flags. Following are the menu flags associated with the menu item
    UINT GetMenuState(HMENU hMenu, UINT uId, UINT uFlags);

    /// Registers a new clipboard format. This format can then be used as a valid clipboard format
    ///
    /// @param lpszFormat The name of the new format
    /// @return If the function succeeds, the return value identifies the registered clipboard format. If the function fails, the return value is zero
    UINT RegisterClipboardFormatW(LPCWSTR lpszFormat);

    /// Indicates to the system that a thread has made a request to terminate. It is typically used in response to a WM_DESTROY message.
    ///
    /// @param nExitCode The application exit code. This is used as the wParam parameter of the WM_QUIT message
    void PostQuitMessage(int nExitCode);
}
