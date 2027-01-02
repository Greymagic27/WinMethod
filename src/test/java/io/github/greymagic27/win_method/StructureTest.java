package io.github.greymagic27.win_method;

import io.github.greymagic27.win_method.types.Commctrl;
import io.github.greymagic27.win_method.types.Commdlg;
import io.github.greymagic27.win_method.types.DpApi;
import io.github.greymagic27.win_method.types.GuidDef;
import io.github.greymagic27.win_method.types.MinWinBase;
import io.github.greymagic27.win_method.types.MmSysCom;
import io.github.greymagic27.win_method.types.MmeApi;
import io.github.greymagic27.win_method.types.ProcessThreadsApi;
import io.github.greymagic27.win_method.types.WinCrypt;
import io.github.greymagic27.win_method.types.WinDef;
import io.github.greymagic27.win_method.types.WinGdi;
import io.github.greymagic27.win_method.types.WinUser;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SuppressWarnings("deprecation")
class StructureTest {

    @Test
    void testWrite() {
        Point p = new Point();
        p.x = 10;
        p.y = 20;
        p.write();
        Pointer ptr = p.pointer();
        assertEquals(10, ptr.segment.get(ValueLayout.JAVA_INT, 0));
        assertEquals(20, ptr.segment.get(ValueLayout.JAVA_INT, 4));
    }

    @Test
    void testRead() {
        Point p = new Point();
        Pointer ptr = p.pointer();
        ptr.segment.set(ValueLayout.JAVA_INT, 0, 500);
        ptr.segment.set(ValueLayout.JAVA_INT, 4, 1000);
        p.read();
        assertEquals(500, p.x);
        assertEquals(1000, p.y);
    }

    @Test
    void testMixedTypes() {
        @Structure.FieldOrder({"id", "active", "value"})
        class DataBundle extends Structure {
            private long id;
            private boolean active;
            private double value;
        }
        DataBundle db = new DataBundle();
        db.id = 0xDEADBEEFL;
        db.active = true;
        db.value = 9999.99;
        Pointer ptr = db.pointer();
        assertEquals(0xDEADBEEFL, ptr.segment.get(ValueLayout.JAVA_LONG, 0));
        assertEquals(1, ptr.segment.get(ValueLayout.JAVA_INT, 8));
        assertEquals(9999.99, ptr.segment.get(ValueLayout.JAVA_DOUBLE, 16));
        db.id = 0;
        db.read();
        assertEquals(0xDEADBEEFL, db.id);
        assertEquals(9999.99, db.value);
        assertTrue(db.active);
    }

    @Test
    void testBooleanType() {
        @SuppressWarnings("unused")
        @Structure.FieldOrder("b")
        class Bool extends Structure {
            private boolean b;
        }
        Bool st = new Bool();
        Pointer ptr = st.pointer();
        st.b = false;
        st.pointer();
        assertEquals(0, ptr.segment.get(ValueLayout.JAVA_INT, 0));
        st.b = true;
        st.pointer();
        assertEquals(1, ptr.segment.get(ValueLayout.JAVA_INT, 0));
        st.b = false;
        st.read();
        assertTrue(st.b);
    }

    @Test
    void testPointerType() {
        @SuppressWarnings("unused")
        @Structure.FieldOrder("addr")
        class WithPointer extends Structure {
            private Pointer addr;
        }
        WithPointer wp = new WithPointer();
        wp.addr = new Pointer(MemorySegment.ofAddress(0x9999));
        wp.pointer();
        assertEquals(0x9999, wp.pointer().segment.get(ValueLayout.ADDRESS, 0).address());
    }

    @Test
    void testStringType() {
        @SuppressWarnings("unused")
        @Structure.FieldOrder("str")
        class WithString extends Structure {
            private String str;
        }
        WithString ws = new WithString();
        ws.str = "test string";
        MemorySegment strAddress = ws.pointer().segment.get(ValueLayout.ADDRESS, 0);
        Pointer strPtr = new Pointer(strAddress.reinterpret(("test string".length() + 1) * 2));
        assertEquals("test string", strPtr.getWideString(0));
    }

    @Test
    void testMissingAnnotation() {
        class Invalid extends Structure {
        }
        assertThrows(IllegalStateException.class, Invalid::new, "Throws IllegalStateException if no @FieldOrder annotation is provided");
    }

    @Test
    void testMismatchFields() {
        @SuppressWarnings("unused")
        @Structure.FieldOrder("x")
        class Mismatch extends Structure {
            private int x;
            private int y;
        }
        IllegalStateException e = assertThrows(IllegalStateException.class, Mismatch::new);
        assertTrue(e.getMessage().contains("Missing from @FieldOrder"));
    }

    @Test
    void testGhostFields() {
        @Structure.FieldOrder({"x", "ghost"})
        class GhostField extends Structure {
        }
        RuntimeException e = assertThrows(RuntimeException.class, GhostField::new);
        assertTrue(e.getMessage().contains("no such field(s) exist"));
    }

    @Test
    void testMultipleGhostFields() {
        @Structure.FieldOrder({"x", "ghost1", "ghost2"})
        class MultipleGhostFields extends Structure {
        }
        RuntimeException e = assertThrows(RuntimeException.class, MultipleGhostFields::new);
        assertTrue(e.getMessage().contains("ghost1"));
        assertTrue(e.getMessage().contains("ghost2"));
    }



    @Test
    void testToString() {
        Point p = new Point();
        p.x = 42;
        p.y = 7;
        String str = p.toString();
        assertEquals(42, p.pointer().segment.get(ValueLayout.JAVA_INT, 0));
        assertTrue(str.contains("Point"));
        assertTrue(str.contains("x=42"));
        assertTrue(str.contains("y=7"));
    }

    @Test
    void testAlignmentPadding() {
        @SuppressWarnings("unused")
        @Structure.FieldOrder({"b", "l"})
        class Aligned extends Structure {
            private byte b;
            private long l;
        }
        Aligned s = new Aligned();
        s.b = (byte) 0xAA;
        s.l = 0xBBBBBBBBBBBBBBBBL;
        s.write();
        MemorySegment seg = s.pointer().segment;
        assertEquals((byte) 0XAA, seg.get(ValueLayout.JAVA_BYTE, 0));
        assertEquals(0xBBBBBBBBBBBBBBBBL, seg.get(ValueLayout.JAVA_LONG, 8));
    }

    @Test
    void testCaseSensitivityEnforcement() {
        @SuppressWarnings("unused")
        @Structure.FieldOrder({"x", "y"})
        class TestClass extends Structure {
            private int x;
            private int Y;
        }
        @SuppressWarnings("unused")
        @Structure.FieldOrder({"X", "Y"})
        class TestClass2 extends Structure {
            private int x;
            private int y;
        }
        RuntimeException e = assertThrows(RuntimeException.class, TestClass::new);
        RuntimeException e2 = assertThrows(RuntimeException.class, TestClass2::new);
        assertTrue(e.getMessage().contains("no such field(s) exist"));
        assertTrue(e.getMessage().contains("y"));
        assertTrue(e2.getMessage().contains("no such field(s) exist"));
        assertTrue(e2.getMessage().contains("X"));
        assertTrue(e2.getMessage().contains("Y"));
    }

    @Test
    void testAutoFieldOrder() {
        @Structure.AutoFieldOrder
        class AutoOrder extends Structure {
            private int first;
            private long second;
            private short third;
        }
        AutoOrder st = new AutoOrder();
        st.first = 100;
        st.second = 350L;
        st.third = 50;
        MemorySegment segment = st.pointer().segment;
        assertEquals(100, segment.get(ValueLayout.JAVA_INT, 0));
        assertEquals(350L, segment.get(ValueLayout.JAVA_LONG, 8));
        assertEquals((short) 50, segment.get(ValueLayout.JAVA_SHORT, 16));
        st.first = 0;
        st.second = 0;
        st.third = 0;
        st.read();
        assertEquals(100, st.first);
        assertEquals(350L, st.second);
        assertEquals((short) 50, st.third);
    }

    @Test
    void testFieldOrder() {
        @Structure.FieldOrder({"third", "first", "second"})
        class ExplicitOrder extends Structure {
            private int first;
            private long second;
            private short third;
        }
        ExplicitOrder st = new ExplicitOrder();
        st.first = 100;
        st.second = 350L;
        st.third = 50;
        MemorySegment seg = st.pointer().segment;
        assertEquals((short) 50, seg.get(ValueLayout.JAVA_SHORT, 0));
        assertEquals(100, seg.get(ValueLayout.JAVA_INT, 4));
        assertEquals(350L, seg.get(ValueLayout.JAVA_LONG, 8));
        st.first = 0;
        st.second = 0;
        st.third = 0;
        st.read();
        assertEquals(100, st.first);
        assertEquals(350L, st.second);
        assertEquals((short) 50, st.third);
    }

    @Test
    void testNestedStructureField() {
        Outer o = new Outer();
        o.inner.a = 1;
        o.inner.b = 2;
        o.c = 3;
        MemorySegment seg = o.pointer().segment;
        assertEquals(1, seg.get(ValueLayout.JAVA_INT, 0));
        assertEquals(2, seg.get(ValueLayout.JAVA_INT, 4));
        assertEquals(3, seg.get(ValueLayout.JAVA_INT, 8));
        o.inner.a = 0;
        o.inner.b = 0;
        o.c = 0;
        o.read();
        assertEquals(1, o.inner.a);
        assertEquals(2, o.inner.b);
        assertEquals(3, o.c);
    }

    @Test
    void testNestedStructureAndUnion() {
        @SuppressWarnings("unused")
        @Structure.AutoFieldOrder
        class OuterStruct extends Structure {
            long first;
            long second;
            InnerUnion union;
            Pointer handle;

            @AutoFieldOrder
            static class InnerStruct extends Structure {
                int offset;
                int offsetHigh;
            }

            @AutoFieldOrder
            static class InnerUnion extends Union {
                InnerStruct inner;
                Pointer pointer;
            }
        }
        OuterStruct outer = new OuterStruct();
        assertEquals(32, outer.size());
        assertEquals(8, outer.union.size());
        assertEquals(8, outer.union.inner.size());
        MemorySegment segment = outer.pointer().segment;
        assertEquals(0, segment.get(ValueLayout.JAVA_LONG, 0));
        assertEquals(0, segment.get(ValueLayout.JAVA_LONG, 8));
        assertEquals(0, segment.get(ValueLayout.JAVA_INT, 16));
        assertEquals(0, segment.get(ValueLayout.JAVA_INT, 20));
        assertEquals(0, segment.get(ValueLayout.ADDRESS, 24).address());
    }

    @Test
    void testPack() {
        @SuppressWarnings("unused")
        @Structure.Pack(1)
        @Structure.AutoFieldOrder
        class Pack1 extends Structure {
            byte b;
            int i;
        }
        @SuppressWarnings("unused")
        @Structure.Pack(2)
        @Structure.AutoFieldOrder
        class Pack2 extends Structure {
            byte b;
            int i;
        }
        @SuppressWarnings("unused")
        @Structure.AutoFieldOrder
        class NoPack extends Structure {
            byte b;
            int i;
        }
        assertEquals(5, new Pack1().size());
        assertEquals(6, new Pack2().size());
        assertEquals(8, new NoPack().size());
    }

    @Test
    void testPackArray() {
        @SuppressWarnings("unused")
        @Structure.Pack(1)
        @Structure.AutoFieldOrder
        class Packed extends Structure {
            byte b;
            @Structure.ArrayLength(2)
            int[] values;
        }
        assertEquals(9, new Packed().size());
    }

    @Test
    void testNullStructureArrayElement() {
        ArrayStruct s = new ArrayStruct();
        s.items[1] = null;
        IllegalStateException write = assertThrows(IllegalStateException.class, s::write);
        IllegalStateException read = assertThrows(IllegalStateException.class, s::read);
        assertTrue(write.getMessage().contains("Element 1 of structure array field items cannot be null"));
        assertTrue(read.getMessage().contains("Element 1 of structure array field items cannot be null"));
    }

    @Test
    void testArrayElementLayoutGuards() throws NoSuchMethodException, NoSuchFieldException {
        ArrayStruct s = new ArrayStruct();
        Method method = Structure.class.getDeclaredMethod("getArrayElementLayout", Field.class);
        method.setAccessible(true);
        Field inaccessible = ArrayStruct.class.getDeclaredField("items");
        InvocationTargetException access = assertThrows(InvocationTargetException.class, () -> method.invoke(s, inaccessible));
        assertTrue(access.getCause().getMessage().contains("IllegalAccessException"));
        s.items[0] = null;
        InvocationTargetException element = assertThrows(InvocationTargetException.class, () -> method.invoke(s, s.fields.get("items")));
        assertTrue(element.getCause().getMessage().contains("has an uninitialised element at index 0"));
    }

    @Test
    void testInaccessibleArrayField() {
        ArrayStruct s = new ArrayStruct();
        s.fields.get("values").setAccessible(false);
        RuntimeException e = assertThrows(RuntimeException.class, s::read);
        assertTrue(e.getMessage().contains("IllegalAccessException"));
    }

    @Test
    void testNullNestedStructure() {
        Outer o = new Outer();
        o.inner = null;
        IllegalStateException write = assertThrows(IllegalStateException.class, o::write);
        IllegalStateException read = assertThrows(IllegalStateException.class, o::read);
        assertTrue(write.getMessage().contains("Nested structure field inner cannot be null"));
        assertTrue(read.getMessage().contains("Nested structure field : inner cannot be null"));
    }

    @Test
    void testInaccessibleNestedField() {
        Outer o = new Outer();
        o.fields.get("inner").setAccessible(false);
        RuntimeException e = assertThrows(RuntimeException.class, o::read);
        assertTrue(e.getMessage().contains("IllegalAccessException"));
    }

    @Test
    void testInaccessiblePrimitiveField() {
        Point p = new Point();
        p.fields.get("x").setAccessible(false);
        RuntimeException write = assertThrows(RuntimeException.class, p::write);
        RuntimeException read = assertThrows(RuntimeException.class, p::read);
        assertTrue(write.getMessage().contains("IllegalAccessException"));
        assertTrue(read.getMessage().contains("IllegalAccessException"));
    }

    @Test
    void testToStringInaccessibleField() {
        NoWrite s = new NoWrite();
        s.fields.get("x").setAccessible(false);
        RuntimeException e = assertThrows(RuntimeException.class, s::toString);
        assertTrue(e.getMessage().contains("IllegalAccessException"));
    }

    @Test
    void testDefaultValueCannotBeCreated() throws ReflectiveOperationException {
        record Holder(Number value) {}
        Method method = Structure.class.getDeclaredMethod("createDefaultValue", Field.class);
        method.setAccessible(true);
        Field field = Holder.class.getDeclaredField("value");
        InvocationTargetException e = assertThrows(InvocationTargetException.class, () -> method.invoke(new Point(), field));
        assertEquals("Could not initialise structure field of type " + Number.class, e.getCause().getMessage());
    }

    @Test
    void testArrayElementCannotBeCreated() throws NoSuchMethodException {
        Method method = Structure.class.getDeclaredMethod("instantiateStructure", Class.class);
        method.setAccessible(true);
        InvocationTargetException e = assertThrows(InvocationTargetException.class, () -> method.invoke(new Point(), Structure.class));
        assertEquals("Could not initialise structure array element of type " + Structure.class, e.getCause().getMessage());
    }

    @Test
    void testSetInaccessibleField() throws ReflectiveOperationException {
        Method method = Structure.class.getDeclaredMethod("setFieldValue", Field.class, Object.class);
        method.setAccessible(true);
        Field field = ArrayStruct.class.getDeclaredField("values");
        InvocationTargetException e = assertThrows(InvocationTargetException.class, () -> method.invoke(new ArrayStruct(), field, new int[2]));
        assertTrue(e.getCause().getMessage().contains("IllegalAccessException"));
    }

    @Test
    void testFindStaticField() throws ReflectiveOperationException {
        Method method = Structure.class.getDeclaredMethod("findField", String.class);
        method.setAccessible(true);
        assertNull(method.invoke(new Point(), "unused"));
    }

    @Test
    void testStructureSizes() {
        assertEquals(152, new Commdlg.OPENFILENAMEW().size());
        assertEquals(8, new WinDef.POINT().size());
        assertEquals(16, new WinDef.RECT().size());
        assertEquals(48, new WinUser.MSG().size());
        assertEquals(72, new WinUser.PAINTSTRUCT().size());
        assertEquals(80, new WinUser.WNDCLASSEXW().size());
        assertEquals(44, new WinGdi.BITMAPINFO().size());
        assertEquals(40, new WinGdi.BITMAPINFOHEADER().size());
        assertEquals(4, new WinGdi.RGBQUAD().size());
        assertEquals(592, new MinWinBase.WIN32_FIND_DATAW().size());
        assertEquals(8, new MinWinBase.FILETIME().size());
        assertEquals(24, new MinWinBase.SECURITY_ATTRIBUTES().size());
        assertEquals(32, new MinWinBase.OVERLAPPED().size());
        assertEquals(104, new ProcessThreadsApi.STARTUPINFOW().size());
        assertEquals(24, new ProcessThreadsApi.PROCESS_INFORMATION().size());
        assertEquals(18, new MmeApi.WAVEFORMATEX().size());
        assertEquals(48, new MmeApi.WAVEHDR().size());
        assertEquals(12, new MmSysCom.MMTIME().size());
        assertEquals(8, new Commctrl.INITCOMMONCONTROLSEX().size());
        assertEquals(84, new MmeApi.WAVEOUTCAPSW().size());
        assertEquals(16, new WinCrypt.DATA_BLOB().size());
        assertEquals(24, new DpApi.CRYPTPROTECT_PROMPTSTRUCT().size());
        assertEquals(16, new GuidDef.GUID().size());
    }

    @Structure.AutoFieldOrder
    static class Inner extends Structure {
        private int a;
        private int b;
    }

    @Structure.AutoFieldOrder
    static class Outer extends Structure {
        private Inner inner;
        private int c;
    }

    @SuppressWarnings("unused")
    @Structure.AutoFieldOrder
    private static class Point extends Structure {
        private int x;
        private int y;
        private static int unused;
    }

    @SuppressWarnings("unused")
    @Structure.AutoFieldOrder
    static class ArrayStruct extends Structure {
        @Structure.ArrayLength(2)
        private int[] values;
        @Structure.ArrayLength(2)
        private Inner[] items;
    }

    @SuppressWarnings("unused")
    @Structure.AutoFieldOrder
    static class NoWrite extends Structure {
        private int x;

        @Override
        public void write() {
        }
    }
}