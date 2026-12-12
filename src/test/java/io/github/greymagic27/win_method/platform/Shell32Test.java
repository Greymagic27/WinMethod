package io.github.greymagic27.win_method.platform;

import io.github.greymagic27.win_method.BaseTsd.SIZE_T;
import io.github.greymagic27.win_method.Memory;
import io.github.greymagic27.win_method.ShellApi.HDROP;
import io.github.greymagic27.win_method.WinDef.BOOL;
import io.github.greymagic27.win_method.WinDef.HGLOBAL;
import io.github.greymagic27.win_method.WinDef.HWND;
import io.github.greymagic27.win_method.WinDef.LPVOID;
import io.github.greymagic27.win_method.WinDef.UINT;
import io.github.greymagic27.win_method.WinNT.LPWSTR;
import io.github.greymagic27.win_method.methods.CreateWindow;
import io.github.greymagic27.win_method.types.WinBase;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.nio.charset.StandardCharsets;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Shell32Test {

    private static final Shell32 shell32 = Shell32.INSTANCE;
    private static final Kernel32 kernel32 = Kernel32.INSTANCE;
    private HWND window;

    private static @NonNull HDROP createDrop(String filename) {
        byte[] fileList = (filename + "\0\0").getBytes(StandardCharsets.UTF_16LE);
        int headerSize = 20;
        HGLOBAL hglobal = kernel32.GlobalAlloc(new UINT(WinBase.GHND), new SIZE_T(headerSize + fileList.length));
        assertFalse(hglobal.isNull());
        boolean locked = false;
        boolean transferred = false;
        try {
            LPVOID memory = kernel32.GlobalLock(hglobal);
            assertFalse(memory.isNull());
            locked = true;
            MemorySegment segment = memory.segment.reinterpret(headerSize + fileList.length);
            segment.set(ValueLayout.JAVA_INT, 0, headerSize);
            segment.set(ValueLayout.JAVA_INT, 4, 0);
            segment.set(ValueLayout.JAVA_INT, 8, 0);
            segment.set(ValueLayout.JAVA_INT, 12, 0);
            segment.set(ValueLayout.JAVA_INT, 16, 1);
            segment.asSlice(headerSize, fileList.length).copyFrom(MemorySegment.ofArray(fileList));
            kernel32.GlobalUnlock(hglobal);
            locked = false;
            HDROP hdrop = new HDROP(hglobal.segment);
            transferred = true;
            return hdrop;
        } finally {
            if (locked) kernel32.GlobalUnlock(hglobal);
            if (!transferred) kernel32.GlobalFree(hglobal);
        }
    }

    @BeforeEach
    void setUp() {
        window = CreateWindow.createStaticWindow(null, null, 0, 1, 1, 800, 600);
        assertNotNull(window);
        assertFalse(window.isNull());
    }

    @AfterEach
    void tearDown() {
        User32.INSTANCE.DestroyWindow(window);
    }

    @Test
    void testDragAcceptFiles() {
        assertDoesNotThrow(() -> shell32.DragAcceptFiles(window, new BOOL(1)));
        assertDoesNotThrow(() -> shell32.DragAcceptFiles(window, new BOOL(0)));
    }

    @Test
    void testDragQueryFile() {
        String file = "test.txt";
        HDROP hdrop = createDrop(file);
        try {
            assertEquals(1, shell32.DragQueryFileW(hdrop, new UINT(-1), null, new UINT(0)).intValue());
            UINT length = shell32.DragQueryFileW(hdrop, new UINT(0), null, new UINT(0));
            assertEquals(file.length(), length.intValue());
            try (Memory buffer = new Memory((length.intValue() + 1) * 2L)) {
                UINT copied = shell32.DragQueryFileW(hdrop, new UINT(0), new LPWSTR(buffer.segment), new UINT(length.intValue() + 1));
                assertEquals(file.length(), copied.intValue());
                assertEquals(file, buffer.getWideString(0));
            }
        } finally {
            shell32.DragFinish(hdrop);
        }
    }

    @Test
    void testDragQueryFileTruncatesToBuffer() {
        HDROP hDrop = createDrop("test.txt");
        try (Memory buffer = new Memory(5 * 2)) {
            UINT copied = shell32.DragQueryFileW(hDrop, new UINT(0), new LPWSTR(buffer.segment), new UINT(5));
            assertEquals(4, copied.intValue());
            assertEquals("test", buffer.getWideString(0));
            assertEquals(0, buffer.segment.get(ValueLayout.JAVA_SHORT, 8));
        } finally {
            shell32.DragFinish(hDrop);
        }
    }

    @Test
    void testDragFinish() {
        HDROP hdrop = createDrop("test.txt");
        HGLOBAL hglobal = new HGLOBAL(hdrop.segment);
        assertTrue(kernel32.GlobalSize(hglobal).longValue() > 0);
        shell32.DragFinish(hdrop);
        assertEquals(0, kernel32.GlobalSize(hglobal).longValue());
    }
}