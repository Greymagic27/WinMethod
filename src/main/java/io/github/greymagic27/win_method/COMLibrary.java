package io.github.greymagic27.win_method;

import io.github.greymagic27.win_method.WinDef.ULONG;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.foreign.Arena;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.jspecify.annotations.NonNull;

public interface COMLibrary {

    static <T extends COMLibrary> T load(@NonNull Class<T> interfaceType, Pointer instance) {
        NativeCOMLibrary nativeLibrary = new NativeCOMLibrary(instance);
        InvocationHandler handler = (_, method, args) -> {
            if (method.getDeclaringClass() == Object.class) return method.invoke(nativeLibrary, args);
            if (method.getName().equals("pointer") && method.getParameterCount() == 0) return instance;
            MethodHandle target = nativeLibrary.handleFor(method);
            Class<?>[] paramTypes = method.getParameterTypes();
            try (Arena callArena = Arena.ofConfined()) {
                Object[] nativeArgs = new Object[paramTypes.length];
                for (int i = 0; i < paramTypes.length; i++) {
                    Object arg = args == null ? null : args[i];
                    nativeArgs[i] = TypeMapper.toNative(arg, paramTypes[i], callArena);
                }
                Object result = target.invokeWithArguments(nativeArgs);
                if (args != null) {
                    for (Object arg : args) {
                        if (arg instanceof Structure structArg) {
                            structArg.read();
                        }
                    }
                }
                return TypeMapper.fromNative(result, method.getReturnType());
            }
        };
        return interfaceType.cast(Proxy.newProxyInstance(interfaceType.getClassLoader(), new Class<?>[]{interfaceType}, handler));
    }

    Pointer pointer();

    @VTable(2)
    ULONG Release();

    @VTable(1)
    ULONG AddRef();

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.METHOD)
    @interface VTable {
        int value();
    }
}