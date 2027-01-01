package io.github.greymagic27.win_method;

import io.github.greymagic27.win_method.BaseTsd.DWORD_PTR;
import io.github.greymagic27.win_method.BaseTsd.INT32;
import io.github.greymagic27.win_method.BaseTsd.INT_PTR;
import io.github.greymagic27.win_method.BaseTsd.LONG_PTR;
import io.github.greymagic27.win_method.BaseTsd.PUINT32;
import io.github.greymagic27.win_method.BaseTsd.SIZE_T;
import io.github.greymagic27.win_method.BaseTsd.UINT32;
import io.github.greymagic27.win_method.BaseTsd.UINT_PTR;
import io.github.greymagic27.win_method.BaseTsd.ULONG_PTR;
import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.ShellApi.HDROP;
import io.github.greymagic27.win_method.WinDef.ATOM;
import io.github.greymagic27.win_method.WinDef.BOOL;
import io.github.greymagic27.win_method.WinDef.BYTE;
import io.github.greymagic27.win_method.WinDef.COLORREF;
import io.github.greymagic27.win_method.WinDef.HBRUSH;
import io.github.greymagic27.win_method.WinDef.HCURSOR;
import io.github.greymagic27.win_method.WinDef.HDC;
import io.github.greymagic27.win_method.WinDef.HFONT;
import io.github.greymagic27.win_method.WinDef.HGDIOBJ;
import io.github.greymagic27.win_method.WinDef.HGLOBAL;
import io.github.greymagic27.win_method.WinDef.HICON;
import io.github.greymagic27.win_method.WinDef.HINSTANCE;
import io.github.greymagic27.win_method.WinDef.HKEY;
import io.github.greymagic27.win_method.WinDef.HLOCAL;
import io.github.greymagic27.win_method.WinDef.HMENU;
import io.github.greymagic27.win_method.WinDef.HMODULE;
import io.github.greymagic27.win_method.WinDef.HWND;
import io.github.greymagic27.win_method.WinDef.LPARAM;
import io.github.greymagic27.win_method.WinDef.LPBYTE;
import io.github.greymagic27.win_method.WinDef.LPCVOID;
import io.github.greymagic27.win_method.WinDef.LPDWORD;
import io.github.greymagic27.win_method.WinDef.LPVOID;
import io.github.greymagic27.win_method.WinDef.LRESULT;
import io.github.greymagic27.win_method.WinDef.UINT;
import io.github.greymagic27.win_method.WinDef.ULONG;
import io.github.greymagic27.win_method.WinDef.USHORT;
import io.github.greymagic27.win_method.WinDef.WORD;
import io.github.greymagic27.win_method.WinDef.WPARAM;
import io.github.greymagic27.win_method.WinNT.BOOLEAN;
import io.github.greymagic27.win_method.WinNT.HANDLE;
import io.github.greymagic27.win_method.WinNT.HRESULT;
import io.github.greymagic27.win_method.WinNT.LCID;
import io.github.greymagic27.win_method.WinNT.LONG;
import io.github.greymagic27.win_method.WinNT.LONGLONG;
import io.github.greymagic27.win_method.WinNT.LPCWSTR;
import io.github.greymagic27.win_method.WinNT.LPSTR;
import io.github.greymagic27.win_method.WinNT.LPWSTR;
import io.github.greymagic27.win_method.WinNT.PCSTR;
import io.github.greymagic27.win_method.WinNT.PCWSTR;
import io.github.greymagic27.win_method.WinNT.PHANDLE;
import io.github.greymagic27.win_method.WinNT.PLONGLONG;
import io.github.greymagic27.win_method.WinNT.PVOID;
import io.github.greymagic27.win_method.WinNT.SHORT;
import io.github.greymagic27.win_method.WinNT.ULONGLONG;
import io.github.greymagic27.win_method.WinNT.WCHAR;
import io.github.greymagic27.win_method.types.WinDef;
import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Test;

import static java.lang.foreign.ValueLayout.JAVA_INT;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TypeMapperTest {

    @Test
    void testLayoutMappings() {
        for (Class<?> type : List.of(int.class, Integer.class, LONG.class, UINT.class, DWORD.class, COLORREF.class, LCID.class, HRESULT.class, ULONG.class, INT32.class, UINT32.class)) {
            assertEquals(JAVA_INT, TypeMapper.layoutMappings(type));
        }
        for (Class<?> type : List.of(long.class, Long.class, LRESULT.class, LPARAM.class, WPARAM.class, UINT_PTR.class, ULONG_PTR.class, LONG_PTR.class, DWORD_PTR.class, ULONGLONG.class, SIZE_T.class, INT_PTR.class, LONGLONG.class)) {
            assertEquals(ValueLayout.JAVA_LONG, TypeMapper.layoutMappings(type));
        }
        for (Class<?> type : List.of(short.class, Short.class, WORD.class, ATOM.class, SHORT.class, USHORT.class)) {
            assertEquals(ValueLayout.JAVA_SHORT, TypeMapper.layoutMappings(type));
        }
        for (Class<?> type : List.of(byte.class, Byte.class, BYTE.class, BOOLEAN.class)) {
            assertEquals(ValueLayout.JAVA_BYTE, TypeMapper.layoutMappings(type));
        }
        for (Class<?> type : List.of(boolean.class, Boolean.class, BOOL.class)) {
            assertEquals(JAVA_INT, TypeMapper.layoutMappings(type));
        }
        for (Class<?> type : List.of(double.class, Double.class)) {
            assertEquals(ValueLayout.JAVA_DOUBLE, TypeMapper.layoutMappings(type));
        }
        for (Class<?> type : List.of(float.class, Float.class)) {
            assertEquals(ValueLayout.JAVA_FLOAT, TypeMapper.layoutMappings(type));
        }
        for (Class<?> type : List.of(char.class, Character.class, WCHAR.class)) {
            assertEquals(ValueLayout.JAVA_CHAR, TypeMapper.layoutMappings(type));
        }
        for (Class<?> type : List.of(void.class, Void.class)) {
            assertNull(TypeMapper.layoutMappings(type));
        }
        for (Class<?> type : List.of(String.class, Pointer.class, Structure.class, COMLibrary.class, HANDLE.class, LPVOID.class, LPWSTR.class, LPCWSTR.class, LPDWORD.class, PVOID.class, LPCVOID.class, LPBYTE.class, PHANDLE.class, PCWSTR.class, PCSTR.class, LPSTR.class, PLONGLONG.class, PUINT32.class)) {
            assertEquals(ValueLayout.ADDRESS, TypeMapper.layoutMappings(type));
        }
        for (Class<?> type : List.of(HWND.class, HDC.class, HBRUSH.class, HICON.class, HCURSOR.class, HINSTANCE.class, HMENU.class, HGDIOBJ.class, HKEY.class, HFONT.class, HDROP.class, HGLOBAL.class, HLOCAL.class)) {
            assertEquals(ValueLayout.ADDRESS, TypeMapper.layoutMappings(type));
        }
    }

    @Test
    void testLayoutMappingsInvalid() {
        assertThrows(IllegalArgumentException.class, () -> TypeMapper.layoutMappings(Object.class));
    }

    @Test
    void testToNative_String() {
        try (Arena arena = Arena.ofConfined()) {
            Object result = TypeMapper.toNative("test string", String.class, arena);
            assertInstanceOf(MemorySegment.class, result);
            assertNotEquals(MemorySegment.NULL, result);
        }
    }

    @Test
    void testToNative_Pointer() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(4);
            Pointer ptr = new Pointer(segment);
            Object result = TypeMapper.toNative(ptr, Pointer.class, arena);
            assertEquals(segment, result);
        }
    }

    @Test
    void testToNative_PointerSubclass() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            CustomPointer pointer = new CustomPointer(segment);
            Object result = TypeMapper.toNative(pointer, CustomPointer.class, arena);
            assertEquals(segment, result);
        }
    }

    @Test
    void testToNative_PointerSubclassNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, CustomPointer.class, arena));
        }
    }

    @Test
    void testToNative_CustomPointerNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, CustomPointer.class, arena));
        }
    }

    @Test
    void testToNative_Boolean() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(1, TypeMapper.toNative(true, boolean.class, arena));
            assertEquals(0, TypeMapper.toNative(false, Boolean.class, arena));
        }
    }

    @Test
    void testToNative_Null() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, String.class, arena));
            assertEquals(0, TypeMapper.toNative(null, Integer.class, arena));
        }
    }

    @Test
    void testToNative_Structure() {
        @SuppressWarnings({"unused", "deprecation"})
        @Structure.FieldOrder("x")
        class TestPoint extends Structure {
            private int x;
        }
        TestPoint point = new TestPoint();
        try (Arena arena = Arena.ofConfined()) {
            Object result = TypeMapper.toNative(point, Structure.class, arena);
            assertInstanceOf(MemorySegment.class, result);
            assertEquals(point.pointer().segment, result);
        }
    }

    @Test
    void testToNative_Handle() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            HANDLE handle = new HANDLE(segment);
            assertEquals(segment, TypeMapper.toNative(handle, HANDLE.class, arena));
        }
    }

    @Test
    void testToNative_HWND() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            HWND hwnd = new HWND(segment);
            assertEquals(segment, TypeMapper.toNative(hwnd, HWND.class, arena));
        }
    }

    @Test
    void testToNative_HDC() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            HDC hdc = new HDC(segment);
            assertEquals(segment, TypeMapper.toNative(hdc, HDC.class, arena));
        }
    }

    @Test
    void testToNative_HMENU() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            HMENU hmenu = new HMENU(segment);
            assertEquals(segment, TypeMapper.toNative(hmenu, HMENU.class, arena));
        }
    }

    @Test
    void testToNative_HandleNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, HANDLE.class, arena));
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, HWND.class, arena));
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, HDC.class, arena));
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, HMENU.class, arena));
        }
    }

    @Test
    void testToNative_PointerNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, Pointer.class, arena));
        }
    }

    @Test
    void testToNative_StructureNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, Structure.class, arena));
        }
    }

    @Test
    void testToNative_BOOL() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(1, TypeMapper.toNative(new BOOL(1), BOOL.class, arena));
            assertEquals(0, TypeMapper.toNative(new BOOL(0), BOOL.class, arena));
        }
    }

    @Test
    void testToNative_BOOLAnyNonZeroIsTrue() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(99, TypeMapper.toNative(new BOOL(99), BOOL.class, arena));
        }
    }

    @Test
    void testToNativeBOOLNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(0, TypeMapper.toNative(null, BOOL.class, arena));
        }
    }

    @Test
    void testToNative_LRESULT() {
        try (Arena arena = Arena.ofConfined()) {
            LRESULT value = new LRESULT(9999L);
            Object result = TypeMapper.toNative(value, LRESULT.class, arena);
            assertEquals(9999L, result);
        }
    }

    @Test
    void testToNative_LRESULTNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(0L, TypeMapper.toNative(null, LRESULT.class, arena));
        }
    }

    @Test
    void testToNative_LPARAM() {
        try (Arena arena = Arena.ofConfined()) {
            LPARAM value = new LPARAM(9999L);
            Object result = TypeMapper.toNative(value, LPARAM.class, arena);
            assertEquals(9999L, result);
        }
    }

    @Test
    void testToNative_LPARAMNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(0L, TypeMapper.toNative(null, LPARAM.class, arena));
        }
    }

    @Test
    void testToNative_LONG() {
        try (Arena arena = Arena.ofConfined()) {
            LONG value = new LONG(9999);
            Object result = TypeMapper.toNative(value, LONG.class, arena);
            assertEquals(9999, result);
        }
    }

    @Test
    void testToNative_LONGNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(0, TypeMapper.toNative(null, LONG.class, arena));
        }
    }

    @Test
    void testToNative_WORD() {
        try (Arena arena = Arena.ofConfined()) {
            WORD value = new WORD(9999);
            Object result = TypeMapper.toNative(value, WORD.class, arena);
            assertEquals((short) 9999, result);
        }
    }

    @Test
    void testToNative_WORDNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals((short) 0, TypeMapper.toNative(null, WORD.class, arena));
        }
    }

    @Test
    void testToNative_ATOM() {
        try (Arena arena = Arena.ofConfined()) {
            ATOM value = new ATOM((short) 9999);
            Object result = TypeMapper.toNative(value, ATOM.class, arena);
            assertEquals((short) 9999, result);
        }
    }

    @Test
    void testToNative_ATOMNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals((short) 0, TypeMapper.toNative(null, ATOM.class, arena));
        }
    }

    @Test
    void testToNative_WPARAM() {
        try (Arena arena = Arena.ofConfined()) {
            WPARAM value = new WPARAM(9999L);
            Object result = TypeMapper.toNative(value, WPARAM.class, arena);
            assertEquals(9999L, result);
        }
    }

    @Test
    void testToNative_WPARAMNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(0L, TypeMapper.toNative(null, WPARAM.class, arena));
        }
    }

    @Test
    void testToNative_HINSTANCE() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            HINSTANCE hinstance = new HINSTANCE(segment);
            assertEquals(segment, TypeMapper.toNative(hinstance, HINSTANCE.class, arena));
        }
    }

    @Test
    void testToNative_HINSTANCENull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, HINSTANCE.class, arena));
        }
    }

    @Test
    void testToNative_HMODULE() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            HMODULE hModule = new HMODULE(segment);
            assertEquals(segment, TypeMapper.toNative(hModule, HMODULE.class, arena));
        }
    }

    @Test
    void testToNative_HMODULENull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, HMODULE.class, arena));
        }
    }

    @Test
    void testToNative_BYTE() {
        try (Arena arena = Arena.ofConfined()) {
            BYTE value = new BYTE((byte) 15);
            Object result = TypeMapper.toNative(value, BYTE.class, arena);
            assertEquals((byte) 15, result);
        }
    }

    @Test
    void testToNative_BYTENull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals((byte) 0, TypeMapper.toNative(null, BYTE.class, arena));
        }
    }

    @Test
    void testToNative_HCursor() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            HCURSOR hcursor = new HCURSOR(segment);
            assertEquals(segment, TypeMapper.toNative(hcursor, HCURSOR.class, arena));
        }
    }

    @Test
    void testToNative_HCursorNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, HCURSOR.class, arena));
        }
    }

    @Test
    void testToNative_HIcon() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            HICON hicon = new HICON(segment);
            assertEquals(segment, TypeMapper.toNative(hicon, HICON.class, arena));
        }
    }

    @Test
    void testToNative_HIconNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, HICON.class, arena));
        }
    }

    @Test
    void testToNative_HBrush() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            HBRUSH hbrush = new HBRUSH(segment);
            assertEquals(segment, TypeMapper.toNative(hbrush, HBRUSH.class, arena));
        }
    }

    @Test
    void testToNative_HBrushNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, HBRUSH.class, arena));
        }
    }

    @Test
    void testToNative_Callback() {
        @SuppressWarnings("unused")
        @FunctionalInterface
        interface IntCallback extends Callback {
            int run(int value);
        }
        IntCallback cb = (v) -> v;
        assertEquals(ValueLayout.ADDRESS, TypeMapper.layoutMappings(IntCallback.class));
        try (Arena arena = Arena.ofConfined()) {
            Object nativeValue = TypeMapper.toNative(cb, IntCallback.class, arena);
            assertInstanceOf(MemorySegment.class, nativeValue);
            MemorySegment segment = (MemorySegment) nativeValue;
            assertNotEquals(MemorySegment.NULL, segment, "Stub segment should not be NULL");
            MemorySegment expected = CallbackReference.getStub(cb, CallbackReference.descriptorFor(IntCallback.class));
            assertEquals(expected.address(), segment.address());
        }
    }

    @Test
    void testToNative_LPVOID() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            LPVOID lpvoid = new LPVOID(new Pointer(segment));
            assertEquals(segment, TypeMapper.toNative(lpvoid, LPVOID.class, arena));
        }
    }

    @Test
    void testToNative_LPVOIDNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, LPVOID.class, arena));
        }
    }

    @Test
    void testToNative_UINTPTR() {
        try (Arena arena = Arena.ofConfined()) {
            UINT_PTR value = new UINT_PTR(9999L);
            Object result = TypeMapper.toNative(value, UINT_PTR.class, arena);
            assertEquals(9999L, result);
        }
    }

    @Test
    void testToNative_UINTPTRNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(0L, TypeMapper.toNative(null, UINT_PTR.class, arena));
        }
    }

    @Test
    void testToNative_LONGPTR() {
        try (Arena arena = Arena.ofConfined()) {
            LONG_PTR value = new LONG_PTR(9999L);
            Object result = TypeMapper.toNative(value, LONG_PTR.class, arena);
            assertEquals(9999L, result);
        }
    }

    @Test
    void testToNative_LONGPTRNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(0L, TypeMapper.toNative(null, LONG_PTR.class, arena));
        }
    }

    @Test
    void testToNative_SHORT() {
        try (Arena arena = Arena.ofConfined()) {
            SHORT value = new SHORT((short) 9999);
            Object result = TypeMapper.toNative(value, SHORT.class, arena);
            assertEquals((short) 9999, result);
        }
    }

    @Test
    void testToNative_SHORTNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals((short) 0, TypeMapper.toNative(null, SHORT.class, arena));
        }
    }

    @Test
    void testToNative_UINT() {
        try (Arena arena = Arena.ofConfined()) {
            UINT value = new UINT(9999);
            Object result = TypeMapper.toNative(value, UINT.class, arena);
            assertEquals(9999, result);
        }
    }

    @Test
    void testToNative_UINTNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(0, TypeMapper.toNative(null, UINT.class, arena));
        }
    }

    @Test
    void testToNative_DWORD() {
        try (Arena arena = Arena.ofConfined()) {
            DWORD value = new DWORD(9999);
            Object result = TypeMapper.toNative(value, DWORD.class, arena);
            assertEquals(9999, result);
        }
    }

    @Test
    void testToNative_DWORDNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(0, TypeMapper.toNative(null, DWORD.class, arena));
        }
    }

    @Test
    void testToNative_LPWSTRString() {
        try (Arena arena = Arena.ofConfined()) {
            Object result = TypeMapper.toNative("test", LPWSTR.class, arena);
            assertInstanceOf(MemorySegment.class, result);
            assertNotEquals(MemorySegment.NULL, result);
            MemorySegment segment = (MemorySegment) result;
            assertEquals('t', segment.get(ValueLayout.JAVA_CHAR, 0));
            assertEquals('e', segment.get(ValueLayout.JAVA_CHAR, 2));
        }
    }

    @Test
    void testToNative_LPWSTR() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            LPWSTR value = new LPWSTR(segment);
            Object result = TypeMapper.toNative(value, LPWSTR.class, arena);
            assertEquals(segment, result);
        }
    }

    @Test
    void testToNative_LPWSTRNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, LPWSTR.class, arena));
        }
    }

    @Test
    void testToNative_LPCWSTRString() {
        try (Arena arena = Arena.ofConfined()) {
            Object result = TypeMapper.toNative("test", LPCWSTR.class, arena);
            assertInstanceOf(MemorySegment.class, result);
            assertNotEquals(MemorySegment.NULL, result);
            MemorySegment segment = (MemorySegment) result;
            assertEquals('t', segment.get(ValueLayout.JAVA_CHAR, 0));
            assertEquals('e', segment.get(ValueLayout.JAVA_CHAR, 2));
        }
    }

    @Test
    void testToNative_LPCWSTR() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            LPCWSTR value = new LPCWSTR(segment);
            Object result = TypeMapper.toNative(value, LPCWSTR.class, arena);
            assertEquals(segment, result);
        }
    }

    @Test
    void testToNative_LPCWSTRNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, LPCWSTR.class, arena));
        }
    }

    @Test
    void testToNative_HGDIOBJ() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            HGDIOBJ hgdiobj = new HGDIOBJ(segment);
            assertEquals(segment, TypeMapper.toNative(hgdiobj, HGDIOBJ.class, arena));
        }
    }

    @Test
    void testToNative_HGDIOBJNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, HGDIOBJ.class, arena));
        }
    }

    @Test
    void testToNative_WCHAR() {
        try (Arena arena = Arena.ofConfined()) {
            WCHAR value = new WCHAR('A');
            Object result = TypeMapper.toNative(value, WCHAR.class, arena);
            assertEquals('A', result);
        }
    }

    @Test
    void testToNative_WCHARNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals('\0', TypeMapper.toNative(null, WCHAR.class, arena));
        }
    }

    @Test
    void testToNative_LPDWORD() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            LPDWORD lpdword = new LPDWORD(segment);
            Object result = TypeMapper.toNative(lpdword, LPDWORD.class, arena);
            assertEquals(segment, result);
        }
    }

    @Test
    void testToNative_LPDWORDNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, LPDWORD.class, arena));
        }
    }

    @Test
    void testToNative_ULONGPTR() {
        try (Arena arena = Arena.ofConfined()) {
            ULONG_PTR value = new ULONG_PTR(9999L);
            Object result = TypeMapper.toNative(value, ULONG_PTR.class, arena);
            assertEquals(9999L, result);
        }
    }

    @Test
    void testToNative_ULONGPTRNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(0L, TypeMapper.toNative(null, ULONG_PTR.class, arena));
        }
    }

    @Test
    void testToNative_PVOID() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            PVOID pvoid = new PVOID(segment);
            Object result = TypeMapper.toNative(pvoid, PVOID.class, arena);
            assertEquals(segment, result);
        }
    }

    @Test
    void testToNative_PVOIDFromPointer() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            Pointer pointer = new Pointer(segment);
            PVOID pvoid = new PVOID(pointer);
            Object result = TypeMapper.toNative(pvoid, PVOID.class, arena);
            assertEquals(segment, result);
        }
    }

    @Test
    void testToNative_PVOIDNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, PVOID.class, arena));
        }
    }

    @Test
    void testToNative_LPCVOID() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            LPCVOID lpcvoid = new LPCVOID(segment);
            Object result = TypeMapper.toNative(lpcvoid, LPCVOID.class, arena);
            assertEquals(segment, result);
        }
    }

    @Test
    void testToNative_LPCVOIDFromPointer() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            Pointer pointer = new Pointer(segment);
            LPCVOID lpcvoid = new LPCVOID(pointer);
            Object result = TypeMapper.toNative(lpcvoid, LPCVOID.class, arena);
            assertEquals(segment, result);
        }
    }

    @Test
    void testToNative_LPCVOIDNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, LPCVOID.class, arena));
        }
    }


    @Test
    void testToNative_LPVOIDFromPointer() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            Pointer pointer = new Pointer(segment);
            LPVOID lpvoid = new LPVOID(pointer);
            Object result = TypeMapper.toNative(lpvoid, LPVOID.class, arena);
            assertEquals(segment, result);
        }
    }

    @Test
    void testToNative_HFONT() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            HFONT hfont = new HFONT(segment);
            Object result = TypeMapper.toNative(hfont, HFONT.class, arena);
            assertEquals(segment, result);
        }
    }

    @Test
    void testToNative_HFONTNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, HFONT.class, arena));
        }
    }

    @Test
    void testToNative_LPBYTE() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(ValueLayout.JAVA_BYTE);
            LPBYTE value = new LPBYTE(segment);
            Object result = TypeMapper.toNative(value, LPBYTE.class, arena);
            assertEquals(segment, result);
        }
    }

    @Test
    void testToNative_LPBYTENull() {
        try (Arena arena = Arena.ofConfined()) {
            Object result = TypeMapper.toNative(null, LPBYTE.class, arena);
            assertEquals(MemorySegment.NULL, result);
        }
    }

    @Test
    void testToNative_PHANDLE() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(ValueLayout.ADDRESS);
            PHANDLE phandle = new PHANDLE(segment);
            Object result = TypeMapper.toNative(phandle, PHANDLE.class, arena);
            assertEquals(segment, result);
        }
    }

    @Test
    void testToNative_PHANDLENull() {
        try (Arena arena = Arena.ofConfined()) {
            Object result = TypeMapper.toNative(null, PHANDLE.class, arena);
            assertEquals(MemorySegment.NULL, result);
        }
    }

    @Test
    void testToNative_COLORREF() {
        try (Arena arena = Arena.ofConfined()) {
            COLORREF value = new COLORREF(0x112233);
            Object result = TypeMapper.toNative(value, COLORREF.class, arena);
            assertEquals(0x112233, result);
        }
    }

    @Test
    void testToNative_COLORREFNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(0, TypeMapper.toNative(null, COLORREF.class, arena));
        }
    }

    @Test
    void testToNative_LCID() {
        try (Arena arena = Arena.ofConfined()) {
            LCID value = new LCID(1033);
            Object result = TypeMapper.toNative(value, LCID.class, arena);
            assertEquals(1033, result);
        }
    }

    @Test
    void testToNative_LCIDNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(0, TypeMapper.toNative(null, LCID.class, arena));
        }
    }

    @Test
    void testToNative_ULONG() {
        try (Arena arena = Arena.ofConfined()) {
            ULONG value = new ULONG(9999);
            Object result = TypeMapper.toNative(value, ULONG.class, arena);
            assertEquals(9999, result);
        }
    }

    @Test
    void testToNative_ULONGNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(0, TypeMapper.toNative(null, ULONG.class, arena));
        }
    }

    @Test
    void testToNative_USHORT() {
        try (Arena arena = Arena.ofConfined()) {
            USHORT value = new USHORT((short) 9999);
            Object result = TypeMapper.toNative(value, USHORT.class, arena);
            assertEquals((short) 9999, result);
        }
    }

    @Test
    void testToNative_USHORTNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals((short) 0, TypeMapper.toNative(null, USHORT.class, arena));
        }
    }

    @Test
    void testToNative_PCWSTR() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            PCWSTR value = new PCWSTR(segment);
            Object result = TypeMapper.toNative(value, PCWSTR.class, arena);
            assertEquals(segment, result);
        }
    }

    @Test
    void testToNative_PCWSTRNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, PCWSTR.class, arena));
        }
    }

    @Test
    void testToNative_PCSTR() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            PCSTR value = new PCSTR(segment);
            Object result = TypeMapper.toNative(value, PCSTR.class, arena);
            assertEquals(segment, result);
        }
    }

    @Test
    void testToNative_PCSTRNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, PCSTR.class, arena));
        }
    }

    @Test
    void testToNative_ULONGLONG() {
        ULONGLONG value = new ULONGLONG(42L);
        assertEquals(42L, TypeMapper.toNative(value, ULONGLONG.class, null));
    }

    @Test
    void testToNative_ULONGLONGNull() {
        assertEquals(0L, TypeMapper.toNative(null, ULONGLONG.class, null));
    }

    @Test
    void testToNative_BOOLEAN() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals((byte) 1, TypeMapper.toNative(new BOOLEAN(true), BOOLEAN.class, arena));
            assertEquals((byte) 0, TypeMapper.toNative(new BOOLEAN(false), BOOLEAN.class, arena));
        }
    }

    @Test
    void testToNative_BOOLEANAnyNonZeroIsTrue() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals((byte) 2, TypeMapper.toNative(new BOOLEAN((byte) 2), BOOLEAN.class, arena));
            assertEquals((byte) -1, TypeMapper.toNative(new BOOLEAN((byte) -1), BOOLEAN.class, arena));
        }
    }

    @Test
    void testToNative_BOOLEANNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals((byte) 0, TypeMapper.toNative(null, BOOLEAN.class, arena));
        }
    }

    @Test
    void testToNative_HRESULT() {
        HRESULT value = new HRESULT(9999);
        Object result = TypeMapper.toNative(value, HRESULT.class, null);
        assertEquals(9999, result);
    }

    @Test
    void testToNative_HRESULTNull() {
        assertEquals(0, TypeMapper.toNative(null, HRESULT.class, null));
    }

    @Test
    void testToNative_DWORDPTR() {
        try (Arena arena = Arena.ofConfined()) {
            DWORD_PTR value = new DWORD_PTR(9999L);
            Object result = TypeMapper.toNative(value, DWORD_PTR.class, arena);
            assertEquals(9999L, result);
        }
    }

    @Test
    void testToNative_DWORDPTRNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(0L, TypeMapper.toNative(null, DWORD_PTR.class, arena));
        }
    }

    @Test
    void testToNative_LPSTRString() {
        try (Arena arena = Arena.ofConfined()) {
            Object result = TypeMapper.toNative("test", LPSTR.class, arena);
            assertInstanceOf(MemorySegment.class, result);
            assertNotEquals(MemorySegment.NULL, result);
            MemorySegment segment = (MemorySegment) result;
            assertEquals((byte) 't', segment.get(ValueLayout.JAVA_BYTE, 0));
            assertEquals((byte) 'e', segment.get(ValueLayout.JAVA_BYTE, 1));
        }
    }

    @Test
    void testToNative_LPSTR() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            LPSTR value = new LPSTR(segment);
            Object result = TypeMapper.toNative(value, LPSTR.class, arena);
            assertEquals(segment, result);
        }
    }

    @Test
    void testToNative_LPSTRNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, LPSTR.class, arena));
        }
    }

    @Test
    void testToNative_HDROP() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            HDROP hdrop = new HDROP(segment);
            Object result = TypeMapper.toNative(hdrop, HDROP.class, arena);
            assertEquals(segment, result);
        }
    }

    @Test
    void testToNative_HDROPNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, HDROP.class, arena));
        }
    }

    @Test
    void testToNative_HGLOBAL() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            HGLOBAL hglobal = new HGLOBAL(segment);
            assertEquals(segment, TypeMapper.toNative(hglobal, HGLOBAL.class, arena));
        }
    }

    @Test
    void testToNative_HGLOBALNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, HGLOBAL.class, arena));
        }
    }


    @Test
    void testToNative_HLOCAL() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(8);
            HLOCAL hlocal = new HLOCAL(segment);
            assertEquals(segment, TypeMapper.toNative(hlocal, HLOCAL.class, arena));
        }
    }

    @Test
    void testToNative_HLOCALNull() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, HLOCAL.class, arena));
        }
    }

    @Test
    void testToNative_SIZE_T() {
        try (Arena arena = Arena.ofConfined()) {
            SIZE_T size = new SIZE_T(4096L);
            assertEquals(4096L, TypeMapper.toNative(size, SIZE_T.class, arena));
        }
    }

    @Test
    void testToNative_SIZE_T_Null() {
        try (Arena arena = Arena.ofConfined()) {
            assertEquals(0L, TypeMapper.toNative(null, SIZE_T.class, arena));
        }
    }

    @Test
    void testToNative_COMLibrary() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment segment = arena.allocate(ValueLayout.ADDRESS);
            COMLibrary library = COMLibrary.load(COMLibrary.class, new Pointer(segment));
            assertEquals(segment, TypeMapper.toNative(library, COMLibrary.class, arena));
        }
    }

    @Test
    void testToNative_INT_PTR() {
        INT_PTR value = new INT_PTR(9999L);
        Object result = TypeMapper.toNative(value, INT_PTR.class, null);
        assertEquals(9999L, result);
    }

    @Test
    void testToNative_INT_PTRNull() {
        assertEquals(0L, TypeMapper.toNative(null, INT_PTR.class, null));
    }

    @Test
    void testToNative_INT32() {
        INT32 value = new INT32(9999);
        Object result = TypeMapper.toNative(value, INT32.class, null);
        assertEquals(9999, result);
    }

    @Test
    void testToNative_INT32Null() {
        assertEquals(0, TypeMapper.toNative(null, INT32.class, null));
    }

    @Test
    void testToNative_UINT32() {
        UINT32 value = new UINT32(9999);
        Object result = TypeMapper.toNative(value, UINT32.class, null);
        assertEquals(9999, result);
    }

    @Test
    void testToNative_UINT32Null() {
        assertEquals(0, TypeMapper.toNative(null, UINT32.class, null));
    }

    @Test
    void testToNative_LONGLONG() {
        LONGLONG value = new LONGLONG(9999L);
        Object result = TypeMapper.toNative(value, LONGLONG.class, null);
        assertEquals(9999L, result);
    }

    @Test
    void testToNative_LONGLONGNull() {
        assertEquals(0L, TypeMapper.toNative(null, LONGLONG.class, null));
    }

    @Test
    void testToNative_PUINT32() {
        MemorySegment segment = Arena.ofAuto().allocate(4);
        PUINT32 value = new PUINT32(segment);
        Object result = TypeMapper.toNative(value, PUINT32.class, null);
        assertEquals(segment, result);
    }

    @Test
    void testToNative_PUINT32Null() {
        assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, PUINT32.class, null));
    }

    @Test
    void testToNative_PLONGLONG() {
        MemorySegment segment = Arena.ofAuto().allocate(8);
        PLONGLONG value = new PLONGLONG(segment);
        Object result = TypeMapper.toNative(value, PLONGLONG.class, null);
        assertEquals(segment, result);
    }

    @Test
    void testToNative_PLONGLONGNull() {
        assertEquals(MemorySegment.NULL, TypeMapper.toNative(null, PLONGLONG.class, null));
    }

    @Test
    void testFromNative_Pointer() {
        MemorySegment segment = MemorySegment.NULL;
        Object result = TypeMapper.fromNative(segment, Pointer.class);
        assertInstanceOf(Pointer.class, result);
        assertTrue(((Pointer) result).isNull());
    }

    @Test
    void testFromNative_NullPointer() {
        Pointer pointer = (Pointer) TypeMapper.fromNative(MemorySegment.NULL, Pointer.class);
        assertNotNull(pointer);
        assertTrue(pointer.isNull());
    }

    @Test
    void testFromNative_CustomPointer() {
        MemorySegment segment = MemorySegment.ofAddress(0x1234);
        Object result = TypeMapper.fromNative(segment, CustomPointer.class);
        assertInstanceOf(CustomPointer.class, result);
        assertEquals(0x1234, ((CustomPointer) result).segment.address());
    }

    @Test
    void testFromNative_Boolean() {
        assertEquals(true, TypeMapper.fromNative(1, boolean.class));
        assertEquals(false, TypeMapper.fromNative(0, Boolean.class));
    }

    @Test
    void testFromNative_Void() {
        assertNull(TypeMapper.fromNative(null, void.class));
    }

    @Test
    void testFromNative_String() {
        try (Arena arena = Arena.ofConfined()) {
            MemorySegment nativeString = arena.allocateFrom("test", StandardCharsets.UTF_16LE);
            assertEquals("test", TypeMapper.fromNative(nativeString, String.class));
        }
    }

    @Test
    void testFromNative_HWND() {
        MemorySegment segment = MemorySegment.ofAddress(0x9999);
        Object result = TypeMapper.fromNative(segment, HWND.class);
        assertInstanceOf(HWND.class, result);
        assertEquals(0x9999, ((HWND) result).segment.address());
    }

    @Test
    void testFromNative_HDC() {
        MemorySegment segment = MemorySegment.ofAddress(0x9999);
        Object result = TypeMapper.fromNative(segment, HDC.class);
        assertInstanceOf(HDC.class, result);
        assertEquals(0x9999L, ((HDC) result).segment.address());
    }

    @Test
    void testFromNative_HMENU() {
        MemorySegment segment = MemorySegment.ofAddress(0x9999);
        Object result = TypeMapper.fromNative(segment, HMENU.class);
        assertInstanceOf(HMENU.class, result);
        assertEquals(0x9999L, ((HMENU) result).segment.address());
    }

    @Test
    void testFromNative_HandleMissingConstructor() {
        class Bad extends HANDLE {
            Bad() {
                super(MemorySegment.NULL);
            }
        }
        RuntimeException e = assertThrows(RuntimeException.class, () -> TypeMapper.fromNative(MemorySegment.NULL, Bad.class));
        assertTrue(e.getMessage().contains("MemorySegment"));
    }

    @Test
    void testFromNative_PointerMissingConstructor() {
        class BadPointer extends Pointer {
            BadPointer() {
                super(MemorySegment.NULL);
            }
        }
        RuntimeException e = assertThrows(RuntimeException.class, () -> TypeMapper.fromNative(MemorySegment.NULL, BadPointer.class));
        assertTrue(e.getMessage().contains("MemorySegment"));
    }

    @Test
    void testFromNative_BOOL() {
        Object result = TypeMapper.fromNative(1, BOOL.class);
        Object result2 = TypeMapper.fromNative(0, BOOL.class);
        assertInstanceOf(BOOL.class, result);
        assertInstanceOf(BOOL.class, result2);
        assertTrue(((BOOL) result).booleanValue());
        assertFalse(((BOOL) result2).booleanValue());
    }

    @Test
    void testFromNative_BOOLAnyNonZeroIsTrue() {
        Object result = TypeMapper.fromNative(-1, BOOL.class);
        assertInstanceOf(BOOL.class, result);
        assertTrue(((BOOL) result).booleanValue());
    }

    @Test
    void testFromNative_LRESULT() {
        Object result = TypeMapper.fromNative(9999L, LRESULT.class);
        assertInstanceOf(LRESULT.class, result);
        assertEquals(9999L, ((LRESULT) result).longValue());
    }

    @Test
    void testFromNative_LPARAM() {
        Object result = TypeMapper.fromNative(9999L, LPARAM.class);
        assertInstanceOf(LPARAM.class, result);
        assertEquals(9999L, ((LPARAM) result).longValue());
    }

    @Test
    void testFromNative_LONG() {
        Object result = TypeMapper.fromNative(9999, LONG.class);
        assertInstanceOf(LONG.class, result);
        assertEquals(9999, ((LONG) result).intValue());
    }

    @Test
    void testFromNative_WPARAM() {
        Object result = TypeMapper.fromNative(9999L, WPARAM.class);
        assertInstanceOf(WPARAM.class, result);
        assertEquals(9999L, ((WPARAM) result).longValue());
    }

    @Test
    void testFromNative_HINSTANCE() {
        MemorySegment segment = MemorySegment.ofAddress(0x1234);
        Object result = TypeMapper.fromNative(segment, HINSTANCE.class);
        assertInstanceOf(HINSTANCE.class, result);
        assertEquals(0x1234L, ((HINSTANCE) result).segment.address());
    }

    @Test
    void testFromNative_HMODULE() {
        MemorySegment segment = MemorySegment.ofAddress(0x5678);
        Object result = TypeMapper.fromNative(segment, HMODULE.class);
        assertInstanceOf(HMODULE.class, result);
        assertEquals(0x5678L, ((HMODULE) result).segment.address());
    }

    @Test
    void testFromNative_BYTE() {
        Object result = TypeMapper.fromNative((byte) 15, BYTE.class);
        assertInstanceOf(BYTE.class, result);
        assertEquals(15, ((BYTE) result).byteValue());
    }

    @Test
    void testFromNative_HCursor() {
        MemorySegment segment = MemorySegment.ofAddress(0x5678);
        Object result = TypeMapper.fromNative(segment, HCURSOR.class);
        assertInstanceOf(HCURSOR.class, result);
        assertEquals(0x5678L, ((HCURSOR) result).segment.address());
    }

    @Test
    void testFromNative_HIcon() {
        MemorySegment segment = MemorySegment.ofAddress(0x5678);
        Object result = TypeMapper.fromNative(segment, HICON.class);
        assertInstanceOf(HICON.class, result);
        assertEquals(0x5678L, ((HICON) result).segment.address());
    }

    @Test
    void testFromNative_HBrush() {
        MemorySegment segment = MemorySegment.ofAddress(0x5678);
        Object result = TypeMapper.fromNative(segment, HBRUSH.class);
        assertInstanceOf(HBRUSH.class, result);
        assertEquals(0x5678L, ((HBRUSH) result).segment.address());
    }

    @Test
    void testFromNative_WORD() {
        Object result = TypeMapper.fromNative((short) 9999, WORD.class);
        assertInstanceOf(WORD.class, result);
        assertEquals((short) 9999, ((WORD) result).shortValue());
    }

    @Test
    void testFromNative_ATOM() {
        Object result = TypeMapper.fromNative((short) 9999, ATOM.class);
        assertInstanceOf(ATOM.class, result);
        assertEquals((short) 9999, ((ATOM) result).shortValue());
    }

    @Test
    void testFromNative_LPVOID() {
        MemorySegment segment = MemorySegment.ofAddress(0x9999);
        Object result = TypeMapper.fromNative(segment, LPVOID.class);
        assertInstanceOf(LPVOID.class, result);
        assertEquals(0x9999L, ((LPVOID) result).segment.address());
    }

    @Test
    void testFromNative_UINTPTR() {
        Object result = TypeMapper.fromNative(9999L, UINT_PTR.class);
        assertInstanceOf(UINT_PTR.class, result);
        assertEquals(9999L, ((UINT_PTR) result).longValue());
    }

    @Test
    void testFromNative_LONGPTR() {
        Object result = TypeMapper.fromNative(9999L, LONG_PTR.class);
        assertInstanceOf(LONG_PTR.class, result);
        assertEquals(9999L, ((LONG_PTR) result).longValue());
    }

    @Test
    void testFromNative_SHORT() {
        Object result = TypeMapper.fromNative((short) 9999, SHORT.class);
        assertInstanceOf(SHORT.class, result);
        assertEquals((short) 9999, ((SHORT) result).shortValue());
    }

    @Test
    void testFromNative_UINT() {
        Object result = TypeMapper.fromNative(9999, UINT.class);
        assertInstanceOf(UINT.class, result);
        assertEquals(9999, ((UINT) result).intValue());
    }

    @Test
    void testFromNative_DWORD() {
        Object result = TypeMapper.fromNative(9999, DWORD.class);
        assertInstanceOf(DWORD.class, result);
        assertEquals(9999, ((DWORD) result).intValue());
    }

    @Test
    void testFromNative_LPWSTR() {
        MemorySegment segment = MemorySegment.ofAddress(0x1234);
        Object result = TypeMapper.fromNative(segment, LPWSTR.class);
        assertInstanceOf(LPWSTR.class, result);
        assertEquals(0x1234L, ((LPWSTR) result).segment.address());
    }

    @Test
    void testFromNative_LPCWSTR() {
        MemorySegment segment = MemorySegment.ofAddress(0x5678);
        Object result = TypeMapper.fromNative(segment, LPCWSTR.class);
        assertInstanceOf(LPCWSTR.class, result);
        assertEquals(0x5678L, ((LPCWSTR) result).segment.address());
    }

    @Test
    void testFromNative_HGDIOBJ() {
        MemorySegment segment = MemorySegment.ofAddress(0x5678);
        Object result = TypeMapper.fromNative(segment, HGDIOBJ.class);
        assertInstanceOf(HGDIOBJ.class, result);
        assertEquals(0x5678L, ((HGDIOBJ) result).segment.address());
    }

    @Test
    void testFromNative_WCHAR() {
        Object result = TypeMapper.fromNative('A', WCHAR.class);
        assertInstanceOf(WCHAR.class, result);
        assertEquals('A', ((WCHAR) result).charValue());
    }

    @Test
    void testFromNative_WCHARUnicode() {
        Object result = TypeMapper.fromNative('Ω', WCHAR.class);
        assertInstanceOf(WCHAR.class, result);
        assertEquals('Ω', ((WCHAR) result).charValue());
    }


    @Test
    void testFromNative_LPDWORD() {
        MemorySegment segment = MemorySegment.ofAddress(0x1234);
        Object result = TypeMapper.fromNative(segment, LPDWORD.class);
        assertInstanceOf(LPDWORD.class, result);
        assertEquals(0x1234L, ((LPDWORD) result).segment.address());
    }

    @Test
    void testFromNative_ULONGPTR() {
        Object result = TypeMapper.fromNative(9999L, ULONG_PTR.class);
        assertInstanceOf(ULONG_PTR.class, result);
        assertEquals(9999L, ((ULONG_PTR) result).longValue());
    }

    @Test
    void testFromNative_PVOID() {
        MemorySegment segment = MemorySegment.ofAddress(0x1234);
        Object result = TypeMapper.fromNative(segment, PVOID.class);
        assertInstanceOf(PVOID.class, result);
        assertEquals(0x1234L, ((PVOID) result).segment.address());
    }

    @Test
    void testFromNative_LPCVOID() {
        MemorySegment segment = MemorySegment.ofAddress(0x1234);
        Object result = TypeMapper.fromNative(segment, LPCVOID.class);
        assertInstanceOf(LPCVOID.class, result);
        assertEquals(0x1234L, ((LPCVOID) result).segment.address());
    }

    @Test
    void testFromNative_LPCVOIDNull() {
        Object result = TypeMapper.fromNative(MemorySegment.NULL, LPCVOID.class);
        assertInstanceOf(LPCVOID.class, result);
        assertTrue(((LPCVOID) result).isNull());
    }

    @Test
    void testFromNative_HFONT() {
        MemorySegment segment = MemorySegment.ofAddress(0x5678);
        Object result = TypeMapper.fromNative(segment, HFONT.class);
        assertInstanceOf(HFONT.class, result);
        assertEquals(0x5678L, ((HFONT) result).segment.address());
    }

    @Test
    void testFromNative_LPBYTE() {
        MemorySegment segment = MemorySegment.ofAddress(0x1234);
        Object result = TypeMapper.fromNative(segment, LPBYTE.class);
        assertInstanceOf(LPBYTE.class, result);
        assertEquals(segment, ((LPBYTE) result).segment);
    }

    @Test
    void testFromNative_PHANDLE() {
        MemorySegment segment = MemorySegment.ofAddress(0x1234);
        Object result = TypeMapper.fromNative(segment, PHANDLE.class);
        assertInstanceOf(PHANDLE.class, result);
        assertEquals(0x1234L, ((PHANDLE) result).segment.address());
    }

    @Test
    void testFromNative_COLORREF() {
        Object result = TypeMapper.fromNative(0x112233, COLORREF.class);
        assertInstanceOf(COLORREF.class, result);
        assertEquals(0x112233, ((COLORREF) result).intValue());
    }

    @Test
    void testFromNative_LCID() {
        Object result = TypeMapper.fromNative(1033, LCID.class);
        assertInstanceOf(LCID.class, result);
        assertEquals(1033, ((LCID) result).intValue());
    }

    @Test
    void testFromNative_ULONG() {
        Object result = TypeMapper.fromNative(9999, ULONG.class);
        assertInstanceOf(ULONG.class, result);
        assertEquals(9999L, ((ULONG) result).intValue());
    }

    @Test
    void testFromNative_USHOT() {
        Object result = TypeMapper.fromNative((short) 9999, USHORT.class);
        assertInstanceOf(USHORT.class, result);
        assertEquals((short) 9999, ((USHORT) result).shortValue());
    }

    @Test
    void testFromNative_PCWSTR() {
        MemorySegment segment = MemorySegment.ofAddress(0x5678);
        Object result = TypeMapper.fromNative(segment, PCWSTR.class);
        assertInstanceOf(PCWSTR.class, result);
        assertEquals(0x5678L, ((PCWSTR) result).segment.address());
    }

    @Test
    void testFromNative_PCSTR() {
        MemorySegment segment = MemorySegment.ofAddress(0x5678);
        Object result = TypeMapper.fromNative(segment, PCSTR.class);
        assertInstanceOf(PCSTR.class, result);
        assertEquals(0x5678L, ((PCSTR) result).segment.address());
    }

    @Test
    void testFromNative_ULONGLONG() {
        Object result = TypeMapper.fromNative(42L, ULONGLONG.class);
        assertInstanceOf(ULONGLONG.class, result);
        assertEquals(42L, ((ULONGLONG) result).longValue());
    }

    @Test
    void testFromNative_BOOLEAN() {
        Object result = TypeMapper.fromNative((byte) 1, BOOLEAN.class);
        assertInstanceOf(BOOLEAN.class, result);
        assertTrue(((BOOLEAN) result).booleanValue());
        Object result2 = TypeMapper.fromNative((byte) 0, BOOLEAN.class);
        assertInstanceOf(BOOLEAN.class, result2);
        assertFalse(((BOOLEAN) result2).booleanValue());
    }

    @Test
    void testFromNative_BOOLEANAnyNonZeroIsTrue() {
        Object result = TypeMapper.fromNative((byte) 2, BOOLEAN.class);
        assertInstanceOf(BOOLEAN.class, result);
        assertTrue(((BOOLEAN) result).booleanValue());
        Object result2 = TypeMapper.fromNative((byte) -1, BOOLEAN.class);
        assertInstanceOf(BOOLEAN.class, result2);
        assertTrue(((BOOLEAN) result2).booleanValue());
    }

    @Test
    void testFromNative_HRESULT() {
        Object result = TypeMapper.fromNative(9999, HRESULT.class);
        assertInstanceOf(HRESULT.class, result);
        assertEquals(9999, ((HRESULT) result).intValue());
    }

    @Test
    void testFromNative_DWORDPTR() {
        Object result = TypeMapper.fromNative(9999L, DWORD_PTR.class);
        assertInstanceOf(DWORD_PTR.class, result);
        assertEquals(9999L, ((DWORD_PTR) result).longValue());
    }

    @Test
    void testFromNative_LPSTR() {
        MemorySegment segment = MemorySegment.ofAddress(0x1234);
        Object result = TypeMapper.fromNative(segment, LPSTR.class);
        assertInstanceOf(LPSTR.class, result);
        assertEquals(0x1234L, ((LPSTR) result).segment.address());
    }

    @Test
    void testFromNative_HDROP() {
        MemorySegment segment = MemorySegment.ofAddress(0x5678);
        Object result = TypeMapper.fromNative(segment, HDROP.class);
        assertInstanceOf(HDROP.class, result);
        assertEquals(0x5678L, ((HDROP) result).segment.address());
    }

    @Test
    void testFromNative_HGLOBAL() {
        MemorySegment segment = MemorySegment.ofAddress(0x5678);
        Object result = TypeMapper.fromNative(segment, HGLOBAL.class);
        assertInstanceOf(HGLOBAL.class, result);
        assertEquals(0x5678L, ((HGLOBAL) result).segment.address());
    }

    @Test
    void testFromNative_HLOCAL() {
        MemorySegment segment = MemorySegment.ofAddress(0x5678);
        Object result = TypeMapper.fromNative(segment, HLOCAL.class);
        assertInstanceOf(HLOCAL.class, result);
        assertEquals(0x5678L, ((HLOCAL) result).segment.address());
    }


    @Test
    void testFromNative_SIZE_T() {
        Object result = TypeMapper.fromNative(4096L, SIZE_T.class);
        assertInstanceOf(SIZE_T.class, result);
        assertEquals(4096L, ((SIZE_T) result).longValue());
    }

    @Test
    void testFromNative_INT_PTR() {
        Object result = TypeMapper.fromNative(9999L, INT_PTR.class);
        assertInstanceOf(INT_PTR.class, result);
        assertEquals(9999L, ((INT_PTR) result).longValue());
    }

    @Test
    void testFromNative_INT32() {
        Object result = TypeMapper.fromNative(9999, INT32.class);
        assertInstanceOf(INT32.class, result);
        assertEquals(9999, ((INT32) result).intValue());
    }

    @Test
    void testFromNative_UINT32() {
        Object result = TypeMapper.fromNative(9999, UINT32.class);
        assertInstanceOf(UINT32.class, result);
        assertEquals(9999, ((UINT32) result).intValue());
    }

    @Test
    void testFromNative_LONGLONG() {
        Object result = TypeMapper.fromNative(9999L, LONGLONG.class);
        assertInstanceOf(LONGLONG.class, result);
        assertEquals(9999L, ((LONGLONG) result).longValue());
    }

    @Test
    void testFromNative_PLONGLONG() {
        MemorySegment segment = Arena.ofAuto().allocate(8);
        Object result = TypeMapper.fromNative(segment, PLONGLONG.class);
        assertInstanceOf(PLONGLONG.class, result);
        assertEquals(segment, ((PLONGLONG) result).segment);
    }

    @Test
    void testFromNative_PUINT32() {
        MemorySegment segment = Arena.ofAuto().allocate(4);
        Object result = TypeMapper.fromNative(segment, PUINT32.class);
        assertInstanceOf(PUINT32.class, result);
        assertEquals(segment, ((PUINT32) result).segment);
    }

    @Test
    void testFromNative_BoxedVoid() {
        assertNull(TypeMapper.fromNative(null, Void.class));
    }

    @Test
    void testFromNative_StringNull() {
        assertNull(TypeMapper.fromNative(null, String.class));
        assertNull(TypeMapper.fromNative(MemorySegment.NULL, String.class));
    }

    @Test
    void testFromNative_StructureMissingConstructor() {
        class BadStructure extends Structure {

        }
        RuntimeException e = assertThrows(RuntimeException.class, () -> TypeMapper.fromNative(MemorySegment.NULL, BadStructure.class));
        assertEquals(BadStructure.class + " needs a (MemorySegment) constructor", e.getMessage());
    }

    @Test
    void testFromNative_WORDMissingConstructor() {
        class BadWord extends WORD {
            BadWord() {
                super(0);
            }
        }
        RuntimeException e = assertThrows(RuntimeException.class, () -> TypeMapper.fromNative((short) 0, BadWord.class));
        assertEquals("WORD subclass " + BadWord.class + " needs a (short) constructor", e.getMessage());
    }

    @Test
    void testFromNative_DWORDMissingConstructor() {
        class BadDword extends DWORD {
            BadDword() {
                super(0);
            }
        }
        RuntimeException e = assertThrows(RuntimeException.class, () -> TypeMapper.fromNative(0, BadDword.class));
        assertEquals("DWORD subclass " + BadDword.class + " needs an (int) constructor", e.getMessage());
    }

    @Test
    void testFromNative_LONGPTRMissingConstructor() {
        class BadLongPtr extends LONG_PTR {
            BadLongPtr() {
                super(0);
            }
        }
        RuntimeException e = assertThrows(RuntimeException.class, () -> TypeMapper.fromNative(0L, BadLongPtr.class));
        assertEquals(BadLongPtr.class + " needs a (long) constructor", e.getMessage());
    }

    @Test
    void testFromNative_BYTEMissingConstructor() {
        class BadByte extends BYTE {
            BadByte() {
                super((byte) 0);
            }
        }
        RuntimeException e = assertThrows(RuntimeException.class, () -> TypeMapper.fromNative((byte) 0, BadByte.class));
        assertEquals(BadByte.class + " needs a (byte) constructor", e.getMessage());
    }

    @Test
    void testDefaultNativeValue() {
        assertNull(TypeMapper.defaultNativeValue(void.class));
        assertEquals(0.0f, TypeMapper.defaultNativeValue(float.class));
        assertEquals(0.0d, TypeMapper.defaultNativeValue(double.class));
    }

    @Test
    void testPrimitiveReturns() {
        Object floatResult = TypeMapper.fromNative(9999f, float.class);
        assertInstanceOf(Float.class, floatResult);
        assertEquals(9999f, (Float) floatResult, 0.001f);
        assertEquals((short) 5, TypeMapper.fromNative((short) 5, short.class));
        assertEquals(true, TypeMapper.fromNative(1, boolean.class));
        assertEquals('A', TypeMapper.fromNative('A', char.class));
    }

    @Test
    void testNativeStructureConversion() {
        WinDef.POINT p = new WinDef.POINT();
        p.x = new LONG(42);
        p.write();
        WinDef.POINT result = (WinDef.POINT) TypeMapper.fromNative(p.pointer().segment, WinDef.POINT.class);
        assertNotNull(result);
        result.read();
        assertEquals(new LONG(42).intValue(), result.x.intValue());
    }

    @Test
    void testIsReadable() {
        assertFalse(TypeMapper.isReadable(Callback.class));
        assertFalse(TypeMapper.isReadable(String.class));
        assertFalse(TypeMapper.isReadable(Structure.class));
    }

    static class CustomPointer extends Pointer {
        public CustomPointer(MemorySegment segment) {
            super(segment);
        }
    }
}