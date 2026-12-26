package io.github.greymagic27.win_method;

import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class VTableTest {

    @Test
    void testValues() {
        assertEquals(2, ComTestMethods.class, "Release");
        assertEquals(1, ComTestMethods.class, "AddRef");
    }

    @SuppressWarnings("SameParameterValue")
    private void assertEquals(int expected, @NonNull Class<?> interfaceType, String methodName) {
        try {
            Assertions.assertEquals(expected, interfaceType.getDeclaredMethod(methodName).getAnnotation(COMLibrary.VTable.class).value());
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }
}
