package io.github.greymagic27.win_method;

import io.github.greymagic27.win_method.WinDef.ULONG;

public interface ComTestMethods extends COMLibrary {
    @VTable(2)
    ULONG Release();

    @VTable(1)
    ULONG AddRef();
}
