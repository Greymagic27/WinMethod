package io.github.greymagic27.win_method;

import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class VTableTest {

    @Test
    void testValues() {
    }

    @SuppressWarnings("unused")
    private void assertEquals(int expected, @NonNull Class<?> interfaceType, String methodName) {
        try {
            Assertions.assertEquals(expected, interfaceType.getDeclaredMethod(methodName).getAnnotation(COMLibrary.VTable.class).value());
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }
}
