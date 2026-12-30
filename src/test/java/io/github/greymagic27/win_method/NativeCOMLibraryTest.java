package io.github.greymagic27.win_method;

import io.github.greymagic27.win_method.WinNT.HRESULT;
import io.github.greymagic27.win_method.platform.MfPlat;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Method;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NativeCOMLibraryTest {

    private COMLibrary object;
    private NativeCOMLibrary lib;

    @BeforeEach
    void setUp() {
        try (Memory out = new Memory(8)) {
            HRESULT hr = MfPlat.INSTANCE.MFCreateMediaType(out);
            assertTrue(hr.intValue() >= 0);
            Pointer instance = out.getPointer(0);
            object = COMLibrary.load(COMLibrary.class, instance);
            lib = new NativeCOMLibrary(instance);
        }
    }

    @AfterEach
    void tearDown() {
        object.Release();
    }

    @Test
    void testHandleCaching() throws NoSuchMethodException {
        Method method = COMLibrary.class.getMethod("AddRef");
        MethodHandle handle1 = lib.handleFor(method);
        MethodHandle handle2 = lib.handleFor(method);
        assertNotNull(handle1);
        assertNotNull(handle2);
        assertSame(handle1, handle2);
    }

    @Test
    void testHandleUsesVTablePosition() throws Throwable {
        Method method = COMLibrary.class.getMethod("AddRef");
        int count = (int) lib.handleFor(method).invokeWithArguments();
        assertEquals(2, count);
        assertEquals(1, object.Release().intValue());
    }

    @Test
    void testMissingVTableAnnotation() throws NoSuchMethodException {
        @SuppressWarnings("unused")
        interface MockFunction extends COMLibrary {
            void NonExistent();
        }
        Method method = MockFunction.class.getMethod("NonExistent");
        assertThrows(IllegalStateException.class, () -> lib.handleFor(method));
    }

    @Test
    void testVoidReturnType() throws NoSuchMethodException {
        @SuppressWarnings("unused")
        interface MockFunction extends COMLibrary {
            @VTable(1)
            void NonExistent();
        }
        Method method = MockFunction.class.getMethod("NonExistent");
        assertEquals(void.class, lib.handleFor(method).type().returnType());
    }
}