package io.github.greymagic27.win_method.platform;

import io.github.greymagic27.win_method.COMLibrary;
import io.github.greymagic27.win_method.Memory;
import io.github.greymagic27.win_method.Pointer;
import io.github.greymagic27.win_method.WinNT.HRESULT;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class MfPlatTest {

    @Test
    void testMFCreateMediaType() {
        try (Memory ppMfType = new Memory(8)) {
            HRESULT result = MfPlat.INSTANCE.MFCreateMediaType(ppMfType);
            assertEquals(0, result.intValue());
            Pointer mediaTypePointer = ppMfType.getPointer(0);
            assertNotNull(mediaTypePointer);
            COMLibrary mediaType = COMLibrary.load(COMLibrary.class, mediaTypePointer);
            assertEquals(0, mediaType.Release().intValue());
        }
    }
}