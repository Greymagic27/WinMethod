package io.github.greymagic27.win_method.methods;

import io.github.greymagic27.win_method.BaseTsd.SIZE_T;
import io.github.greymagic27.win_method.Memory;
import io.github.greymagic27.win_method.Pointer;
import io.github.greymagic27.win_method.WinDef.HGLOBAL;
import io.github.greymagic27.win_method.WinDef.HWND;
import io.github.greymagic27.win_method.WinDef.LPVOID;
import io.github.greymagic27.win_method.WinDef.UINT;
import io.github.greymagic27.win_method.WinNT.HANDLE;
import io.github.greymagic27.win_method.platform.Kernel32;
import io.github.greymagic27.win_method.platform.User32;
import io.github.greymagic27.win_method.types.WinBase;
import java.util.Optional;
import org.jspecify.annotations.NonNull;

public class Clipboard {

    private Clipboard() {

    }

    public static void setData(HWND owner, UINT format, byte @NonNull [] data) {
        int size = data.length + (data.length & 1);
        HGLOBAL memory = Kernel32.INSTANCE.GlobalAlloc(new UINT(WinBase.GMEM_MOVEABLE), new SIZE_T(size));
        if (memory.isNull()) throw new IllegalStateException("GlobalAlloc failed");
        boolean transferred = false;
        try {
            LPVOID locked = Kernel32.INSTANCE.GlobalLock(memory);
            if (locked.isNull()) throw new IllegalStateException("GlobalLock failed");
            Pointer target = sized(locked, size);
            try (Memory source = new Memory(size)) {
                source.write(0, data, 0, data.length);
                for (int i = 0; i < size; i += 2) target.setShort(i, source.getShort(i));
            }
            Kernel32.INSTANCE.GlobalUnlock(memory);
            if (!User32.INSTANCE.OpenClipboard(owner).booleanValue()) throw new IllegalStateException("OpenClipboard failed");
            try {
                if (!User32.INSTANCE.EmptyClipboard().booleanValue()) throw new IllegalStateException("EmptyClipboard failed");
                if (User32.INSTANCE.SetClipboardData(format, memory).isNull()) throw new IllegalStateException("SetClipboardData failed");
                transferred = true;
            } finally {
                User32.INSTANCE.CloseClipboard();
            }
        } finally {
            if (!transferred) Kernel32.INSTANCE.GlobalFree(memory);
        }
    }

    public static Optional<byte[]> getData(HWND owner, UINT format) {
        if (!User32.INSTANCE.OpenClipboard(owner).booleanValue()) throw new IllegalStateException("OpenClipboard failed");
        try {
            HANDLE handle = User32.INSTANCE.GetClipboardData(format);
            if (handle.isNull()) return Optional.empty();
            HGLOBAL memory = new HGLOBAL(handle.segment);
            int size = Math.toIntExact(Kernel32.INSTANCE.GlobalSize(memory).longValue());
            LPVOID locked = Kernel32.INSTANCE.GlobalLock(memory);
            if (locked.isNull()) throw new IllegalStateException("GlobalLock failed");
            try {
                return Optional.of(sized(locked, size).getByteArray(0, size));
            } finally {
                Kernel32.INSTANCE.GlobalUnlock(memory);
            }
        } finally {
            User32.INSTANCE.CloseClipboard();
        }
    }

    private static Pointer sized(LPVOID locked, long size) {
        try (Memory address = new Memory(8)) {
            address.setPointer(0, locked);
            return address.getPointer(0, size);
        }
    }
}
