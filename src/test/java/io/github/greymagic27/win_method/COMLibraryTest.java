package io.github.greymagic27.win_method;

import io.github.greymagic27.win_method.WinDef.ULONG;
import io.github.greymagic27.win_method.WinNT.HRESULT;
import io.github.greymagic27.win_method.platform.MfPlat;
import java.lang.reflect.Proxy;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class COMLibraryTest {

    Pointer instance;
    COMLibrary object;

    @BeforeEach
    void setUp() {
        try (Memory out = new Memory(8)) {
            HRESULT hr = MfPlat.INSTANCE.MFCreateMediaType(out);
            assertTrue(hr.intValue() >= 0);
            instance = out.getPointer(0);
        }
        object = COMLibrary.load(COMLibrary.class, instance);
    }

    @AfterEach
    void tearDown() {
        object.Release();
    }

    @Test
    void testLoadAndInvoke() {
        assertNotNull(object);
        assertTrue(Proxy.isProxyClass(object.getClass()));
        assertEquals(2, object.AddRef().intValue());
        assertEquals(1, object.Release().intValue());
    }

    @Test
    void testPointer() {
        assertSame(instance, object.pointer());
    }

    @Test
    void testObjectMethods() {
        String toString = object.toString();
        assertNotNull(toString);
        assertTrue(toString.contains("NativeCOMLibrary"));
    }

    @Test
    void testUnsupportedMethodType() {
        interface UnsupportedMethod extends COMLibrary {
            @VTable(1)
            void AddRef(String[] list);
        }
        UnsupportedMethod unsupported = COMLibrary.load(UnsupportedMethod.class, instance);
        assertThrows(IllegalArgumentException.class, () -> unsupported.AddRef(null));
    }

    @Test
    void testMultipleInstances() {
        COMLibrary second = COMLibrary.load(COMLibrary.class, instance);
        assertNotSame(object, second);
        assertEquals(2, object.AddRef().intValue());
        assertEquals(1, second.Release().intValue());
    }

    @Test
    void testPointerWithParameters() {
        interface PointerOverload extends COMLibrary {
            @VTable(1)
            ULONG pointer(int unused);
        }
        PointerOverload overload = COMLibrary.load(PointerOverload.class, instance);
        assertEquals(2, overload.pointer(0).intValue());
        assertEquals(1, object.Release().intValue());
    }
}