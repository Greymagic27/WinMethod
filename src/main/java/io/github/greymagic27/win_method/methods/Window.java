package io.github.greymagic27.win_method.methods;

import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.WinDef.HINSTANCE;
import io.github.greymagic27.win_method.WinDef.HMODULE;
import io.github.greymagic27.win_method.WinDef.HWND;
import io.github.greymagic27.win_method.WinDef.UINT;
import io.github.greymagic27.win_method.WinNT.LPCWSTR;
import io.github.greymagic27.win_method.platform.Kernel32;
import io.github.greymagic27.win_method.platform.User32;
import io.github.greymagic27.win_method.types.WinUser;

/// Helpers to create a window without rewriting lines of code
public class Window {
    private static HWND currentWindow;
    private static HMODULE richEdit;
    private static LPCWSTR className;
    private static int currentWidth;
    private static int currentHeight;

    private Window() {

    }

    /// Creates a basic window
    ///
    /// @param wndproc         Custom wndproc. If you do not want to use a custom wndproc, use {@link WinUser.Wndproc#defaultWndProc()}
    /// @param title           Title of the window
    /// @param width           Width of the window
    /// @param height          Height of the window
    /// @param richEditEnabled Enables rich text via msftedit.dll
    public static void createWindow(WinUser.Wndproc wndproc, String title, int width, int height, boolean richEditEnabled) {
        currentWidth = width;
        currentHeight = height;
        if (richEditEnabled && (richEdit == null || richEdit.isNull())) {
            richEdit = Kernel32.INSTANCE.LoadLibraryW(new LPCWSTR("msftedit.dll"));
            if (richEdit.isNull()) throw new IllegalStateException("Failed to load msftedit.dll, GetLastError: " + Kernel32.INSTANCE.GetLastError());
        }
        className = new LPCWSTR("WindowClass_" + System.nanoTime());
        HINSTANCE hInstance = Kernel32.INSTANCE.GetModuleHandleW(null);
        WinUser.WNDCLASSEXW wc = new WinUser.WNDCLASSEXW();
        wc.cbSize = new UINT(wc.size());
        wc.lpfnWndProc = wndproc;
        wc.hInstance = hInstance;
        wc.lpszClassName = className;
        User32.INSTANCE.RegisterClassExW(wc);
        currentWindow = User32.INSTANCE.CreateWindowExW(new DWORD(0), className, new LPCWSTR(title), new DWORD(WinUser.WS_OVERLAPPEDWINDOW), 0, 0, width, height, null, null, hInstance, null);
        User32.INSTANCE.ShowWindow(currentWindow, WinUser.SW_SHOW);
        User32.INSTANCE.UpdateWindow(currentWindow);
    }

    /// Called to start the program. Without this, the window will open and close immediately
    public static void start() {
        WinUser.MSG msg = new WinUser.MSG();
        while (User32.INSTANCE.GetMessageW(msg, null, new UINT(0), new UINT(0)).booleanValue()) {
            User32.INSTANCE.TranslateMessage(msg);
            User32.INSTANCE.DispatchMessageW(msg);
        }
    }

    /// Sets the window position on the screen
    ///
    /// @param position The position you would like the window to appear in. This is defined by {@link WindowPosition}
    public static void setWindowPosition(WindowPosition position) {
        if (currentWindow == null) throw new IllegalStateException("No window has been created");
        if (position == null) throw new IllegalStateException("Window position must be set using WindowPosition");
        int screenWidth = User32.INSTANCE.GetSystemMetrics(WinUser.SM_CXSCREEN);
        int screenHeight = User32.INSTANCE.GetSystemMetrics(WinUser.SM_CYSCREEN);
        int x = switch (position) {
            case LEFT, TOP_LEFT, BOTTOM_LEFT -> 0;
            case CENTER, TOP, BOTTOM -> (screenWidth - currentWidth) / 2;
            case RIGHT, TOP_RIGHT, BOTTOM_RIGHT -> screenWidth - currentWidth;
        };
        int y = switch (position) {
            case TOP, TOP_LEFT, TOP_RIGHT -> 0;
            case CENTER, LEFT, RIGHT -> (screenHeight - currentHeight) / 2;
            case BOTTOM, BOTTOM_LEFT, BOTTOM_RIGHT -> screenHeight - currentHeight;
        };
        User32.INSTANCE.SetWindowPos(currentWindow, null, x, y, currentWidth, currentHeight, new UINT(WinUser.SWP_NOZORDER));
    }

    /// Returns the current window {@link HWND}
    public static HWND getCurrentWindow() {
        return currentWindow;
    }

    /// Returns the current {@link #className}
    public static LPCWSTR getClassName() {
        return className;
    }

    /// Resets window attributes to 0 or null
    public static void reset() {
        Kernel32.INSTANCE.FreeLibrary(richEdit);
        richEdit = null;
        currentWindow = null;
        currentHeight = 0;
        currentWidth = 0;
    }
}