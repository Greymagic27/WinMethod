package io.github.greymagic27.win_method;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.jspecify.annotations.NonNull;

@CanIgnoreReturnValue
public interface Library {

    static <T extends Library> @NonNull T load(@NonNull Class<T> interfaceType) {
        return load(interfaceType, interfaceType.getSimpleName());
    }

    static <T extends Library> @NonNull T load(@NonNull Class<T> interfaceType, String libraryName) {
        NativeLibrary nativeLibrary = new NativeLibrary(libraryName);
        InvocationHandler handler = (_, method, args) -> {
            if (method.getDeclaringClass() == Object.class) return method.invoke(nativeLibrary, args);
            if (method.getName().equals("GetLastError") && method.getParameterCount() == 0) return LastError.get();
            MethodHandle target = nativeLibrary.handleFor(method);
            Class<?>[] paramTypes = method.getParameterTypes();
            try (Arena callArena = Arena.ofConfined()) {
                MemorySegment state = callArena.allocate(NativeLibrary.captureLayout);
                Object[] nativeArgs = new Object[paramTypes.length + 1];
                nativeArgs[0] = state;
                for (int i = 0; i < paramTypes.length; i++) nativeArgs[i + 1] = TypeMapper.toNative(args[i], paramTypes[i], callArena);
                Object result = target.invokeWithArguments(nativeArgs);
                LastError.set(nativeLibrary.lastError(state));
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

    class LastError {

        private LastError() {

        }

        private static final ThreadLocal<Integer> LAST_ERROR = ThreadLocal.withInitial(() -> 0);

        private static void set(int error) {
            LAST_ERROR.set(error);
        }

        private static int get() {
            return LAST_ERROR.get();
        }
    }
}