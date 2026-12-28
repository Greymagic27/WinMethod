package io.github.greymagic27.win_method;

import java.lang.foreign.FunctionDescriptor;
import java.lang.foreign.Linker;
import java.lang.foreign.MemoryLayout;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jspecify.annotations.NonNull;

public final class NativeCOMLibrary {

    private static final Linker linker = Linker.nativeLinker();
    private final Pointer instance;
    private final Map<Method, MethodHandle> handleCache = new ConcurrentHashMap<>();

    NativeCOMLibrary(Pointer instance) {
        this.instance = instance;
    }

    MethodHandle handleFor(Method method) {
        return handleCache.computeIfAbsent(method, this::buildHandle);
    }

    private MethodHandle buildHandle(@NonNull Method method) {
        COMLibrary.VTable vTable = method.getAnnotation(COMLibrary.VTable.class);
        if (vTable == null) throw new IllegalStateException("Method " + method.getDeclaringClass().getSimpleName() + "." + method.getName() + " must have an @VTable annotation");
        int index = vTable.value();
        long pointerSize = ValueLayout.ADDRESS.byteSize();
        MemorySegment table = instance.segment.reinterpret(pointerSize).get(ValueLayout.ADDRESS, 0);
        MemorySegment address = table.reinterpret((index + 1) * pointerSize).getAtIndex(ValueLayout.ADDRESS, index);
        Class<?>[] paramTypes = method.getParameterTypes();
        MemoryLayout[] argLayouts = new MemoryLayout[paramTypes.length + 1];
        argLayouts[0] = ValueLayout.ADDRESS;
        for (int i = 0; i < paramTypes.length; i++) argLayouts[i + 1] = TypeMapper.layoutMappings(paramTypes[i]);
        MemoryLayout returnLayout = TypeMapper.layoutMappings(method.getReturnType());
        FunctionDescriptor descriptor = returnLayout == null ? FunctionDescriptor.ofVoid(argLayouts) : FunctionDescriptor.of(returnLayout, argLayouts);
        return linker.downcallHandle(address, descriptor).bindTo(instance.segment);
    }
}
