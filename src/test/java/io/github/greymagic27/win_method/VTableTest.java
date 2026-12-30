package io.github.greymagic27.win_method;

import io.github.greymagic27.win_method.platform.com.IMFAttributes;
import io.github.greymagic27.win_method.platform.com.IMFMediaBuffer;
import io.github.greymagic27.win_method.platform.com.IMFSample;
import io.github.greymagic27.win_method.platform.com.IMFSinkWriter;
import io.github.greymagic27.win_method.platform.com.IMFSourceReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class VTableTest {

    @Test
    void testValues() {
        assertEquals(2, COMLibrary.class, "Release");
        assertEquals(1, COMLibrary.class, "AddRef");
        assertEquals(30, IMFAttributes.class, "GetCount");
        assertEquals(24, IMFAttributes.class, "SetGUID");
        assertEquals(10, IMFAttributes.class, "GetGUID");
        assertEquals(21, IMFAttributes.class, "SetUINT32");
        assertEquals(7, IMFAttributes.class, "GetUINT32");
        assertEquals(7, IMFMediaBuffer.class, "GetMaxLength");
        assertEquals(3, IMFMediaBuffer.class, "Lock");
        assertEquals(4, IMFMediaBuffer.class, "Unlock");
        assertEquals(6, IMFMediaBuffer.class, "SetCurrentLength");
        assertEquals(5, IMFMediaBuffer.class, "GetCurrentLength");
        assertEquals(39, IMFSample.class, "GetBufferCount");
        assertEquals(41, IMFSample.class, "ConvertToContiguousBuffer");
        assertEquals(42, IMFSample.class, "AddBuffer");
        assertEquals(36, IMFSample.class, "SetSampleTime");
        assertEquals(38, IMFSample.class, "SetSampleDuration");
        assertEquals(7, IMFSourceReader.class, "SetCurrentMediaType");
        assertEquals(6, IMFSourceReader.class, "GetCurrentMediaType");
        assertEquals(9, IMFSourceReader.class, "ReadSample");
        assertEquals(5, IMFSinkWriter.class, "BeginWriting");
        assertEquals(6, IMFSinkWriter.class, "WriteSample");
        assertEquals(11, IMFSinkWriter.class, "Finalize");
        assertEquals(3, IMFSinkWriter.class, "AddStream");
        assertEquals(4, IMFSinkWriter.class, "SetInputMediaType");
    }

    @Test
    void testAllMethodsHaveVTableAnnotations() throws IOException {
        StringBuilder errors = new StringBuilder();
        try (var files = Files.walk(Path.of("build/classes/java/main/io/github/greymagic27/win_method/platform/com"))) {
            files.filter(path -> path.toString().endsWith(".class")).forEach(path -> {
                try {
                    Class<?> type = Class.forName("io.github.greymagic27.win_method.platform.com." + path.getFileName().toString().replace(".class", ""));
                    for (var method : type.getDeclaredMethods()) {
                        if (method.getAnnotation(COMLibrary.VTable.class) == null) {
                            errors.append(type.getName()).append(".").append(method.getName()).append(" is missing @VTable annotation\n");
                        }
                    }
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
            });
        }
        Assertions.assertTrue(errors.isEmpty(), errors.toString());
    }

    private void assertEquals(int expected, @NonNull Class<?> interfaceType, String methodName) {
        for (var method : interfaceType.getDeclaredMethods()) {
            if (!method.getName().equals(methodName)) continue;
            COMLibrary.VTable vTable = method.getAnnotation(COMLibrary.VTable.class);
            if (vTable == null) throw new AssertionError(methodName + " in " + interfaceType.getName() + " has no @VTable annotation");
            Assertions.assertEquals(expected, vTable.value());
            return;
        }
        throw new AssertionError("Method not found: " + interfaceType.getName() + "." + methodName);
    }
}
