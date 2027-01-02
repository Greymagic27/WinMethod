package io.github.greymagic27.win_method;

import io.github.greymagic27.win_method.WinNT.HRESULT;
import io.github.greymagic27.win_method.platform.Kernel32;
import io.github.greymagic27.win_method.types.WinError;
import org.jspecify.annotations.NonNull;

public class Win32Exception extends RuntimeException {

    private final int errorCode;
    private final int hresult;

    public Win32Exception() {
        this("", Kernel32.INSTANCE.GetLastError());
    }

    public Win32Exception(@NonNull HRESULT hr) {
        this("", hr.intValue() & 0xFFFF, hr.intValue());
    }

    public Win32Exception(String context) {
        this(context + ": ", Kernel32.INSTANCE.GetLastError());
    }

    public Win32Exception(String context, @NonNull HRESULT hr) {
        this(context + ": ", hr.intValue() & 0xFFFF, hr.intValue());
    }

    private Win32Exception(String prefix, int code) {
        this(prefix, code, fromWin32(code));
    }

    private Win32Exception(String prefix, int errorCode, int hresult) {
        super(prefix + String.format("Win32 error %d (HRESULT 0x%08X)", errorCode, hresult));
        this.errorCode = errorCode;
        this.hresult = hresult;
    }

    private static int fromWin32(int code) {
        return code <= 0 ? code : (code & 0xFFFF) | (WinError.FACILITY_WIN32 << 16) | 0x80000000;
    }

    public int getErrorCode() {
        return errorCode;
    }

    public int getHresult() {
        return new HRESULT(hresult).intValue();
    }
}
