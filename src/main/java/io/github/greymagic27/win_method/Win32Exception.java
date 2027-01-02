package io.github.greymagic27.win_method;

import io.github.greymagic27.win_method.WinNT.HRESULT;
import io.github.greymagic27.win_method.platform.Kernel32;
import io.github.greymagic27.win_method.types.WinError;
import org.jspecify.annotations.NonNull;

/// Exception thrown when a Windows API operation fails
public class Win32Exception extends RuntimeException {

    private final int errorCode;
    private final int hresult;

    /// Creates an exception using the last-error code returned by Windows
    public Win32Exception() {
        this("", Kernel32.INSTANCE.GetLastError());
    }

    /// Creates an exception from an HRESULT
    ///
    /// @param hr The HRESULT describing the failure
    public Win32Exception(@NonNull HRESULT hr) {
        this("", hr.intValue() & 0xFFFF, hr.intValue());
    }

    /// Creates an exception using the last-error code returned by Windows
    ///
    /// @param context Additional context describing the failed operation
    public Win32Exception(String context) {
        this(context + ": ", Kernel32.INSTANCE.GetLastError());
    }

    /// Creates an exception from an HRESULT
    ///
    /// @param context Additional context describing the failed operation
    /// @param hr The HRESULT describing the failure
    public Win32Exception(String context, @NonNull HRESULT hr) {
        this(context + ": ", hr.intValue() & 0xFFFF, hr.intValue());
    }

    /// Creates an exception from a Win32 error code
    ///
    /// @param prefix The message prefix
    /// @param code The Win32 error code
    private Win32Exception(String prefix, int code) {
        this(prefix, code, fromWin32(code));
    }

    /// Creates an exception from a Win32 error code and HRESULT
    ///
    /// @param prefix The message prefix
    /// @param errorCode The Win32 error code
    /// @param hresult The corresponding HRESULT
    private Win32Exception(String prefix, int errorCode, int hresult) {
        super(prefix + String.format("Win32 error %d (HRESULT 0x%08X)", errorCode, hresult));
        this.errorCode = errorCode;
        this.hresult = hresult;
    }

    /// Converts a Win32 error code to an HRESULT
    ///
    /// @param code The Win32 error code
    /// @return The corresponding HRESULT
    private static int fromWin32(int code) {
        return code <= 0 ? code : (code & 0xFFFF) | (WinError.FACILITY_WIN32 << 16) | 0x80000000;
    }

    /// Returns the Win32 error code
    ///
    /// @return The Win32 error code
    public int getErrorCode() {
        return errorCode;
    }

    /// Returns the HRESULT associated with this exception
    ///
    /// @return The HRESULT representing the error
    public int getHresult() {
        return new HRESULT(hresult).intValue();
    }
}