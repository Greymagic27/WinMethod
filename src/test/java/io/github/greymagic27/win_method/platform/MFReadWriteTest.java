package io.github.greymagic27.win_method.platform;

import io.github.greymagic27.win_method.COMLibrary;
import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.Memory;
import io.github.greymagic27.win_method.Pointer;
import io.github.greymagic27.win_method.WinDef.ULONG;
import io.github.greymagic27.win_method.WinNT.HRESULT;
import io.github.greymagic27.win_method.WinNT.LPCWSTR;
import io.github.greymagic27.win_method.platform.com.IMFSourceReader;
import io.github.greymagic27.win_method.types.Mfapi;
import java.net.URISyntaxException;
import java.nio.file.Path;
import java.util.Objects;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class MFReadWriteTest {

    @Test
    void testMFCreateSourceReaderFromURL() throws URISyntaxException {
        assertEquals(0, MfPlat.INSTANCE.MFStartup(new ULONG(Mfapi.MF_VERSION), new DWORD(0)).intValue());
        try (Memory ppSourceReader = new Memory(8)) {
            Path wav = Path.of(Objects.requireNonNull(getClass().getResource("/test.wav")).toURI());
            HRESULT result = MFReadWrite.INSTANCE.MFCreateSourceReaderFromURL(new LPCWSTR(wav.toAbsolutePath().toString()), null, ppSourceReader);
            assertEquals(0, result.intValue());
            Pointer source = ppSourceReader.getPointer(0);
            assertFalse(source.isNull());
            IMFSourceReader reader = COMLibrary.load(IMFSourceReader.class, source);
            assertNotNull(reader);
            assertEquals(0, reader.Release().intValue());
        } finally {
            assertEquals(0, MfPlat.INSTANCE.MFShutdown().intValue());
        }
    }
}