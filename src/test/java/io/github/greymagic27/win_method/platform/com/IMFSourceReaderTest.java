package io.github.greymagic27.win_method.platform.com;

import io.github.greymagic27.win_method.COMLibrary;
import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.Memory;
import io.github.greymagic27.win_method.Pointer;
import io.github.greymagic27.win_method.WinDef.LPDWORD;
import io.github.greymagic27.win_method.WinDef.ULONG;
import io.github.greymagic27.win_method.WinNT.LPCWSTR;
import io.github.greymagic27.win_method.WinNT.PLONGLONG;
import io.github.greymagic27.win_method.platform.MfPlat;
import io.github.greymagic27.win_method.platform.MfReadWrite;
import io.github.greymagic27.win_method.types.GuidDef;
import io.github.greymagic27.win_method.types.Mfapi;
import java.net.URISyntaxException;
import java.nio.file.Path;
import java.util.Objects;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static io.github.greymagic27.win_method.types.MfReadWrite.MF_SOURCE_READER_FIRST_AUDIO_STREAM;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class IMFSourceReaderTest {

    private static final MfPlat mfplat = MfPlat.INSTANCE;
    private Memory ppObject;
    private IMFSourceReader reader;

    @BeforeEach
    void setUp() throws URISyntaxException {
        ppObject = new Memory(8);
        assertEquals(0, mfplat.MFStartup(new ULONG(Mfapi.MF_VERSION), new DWORD(0)).intValue());
        Path wav = Path.of(Objects.requireNonNull(getClass().getResource("/test.wav")).toURI());
        assertEquals(0, MfReadWrite.INSTANCE.MFCreateSourceReaderFromURL(new LPCWSTR(wav.toAbsolutePath().toString()), null, ppObject).intValue());
        reader = COMLibrary.load(IMFSourceReader.class, ppObject.getPointer(0));
    }

    @AfterEach
    void tearDown() {
        assertEquals(0, reader.Release().intValue());
        assertEquals(0, mfplat.MFShutdown().intValue());
        ppObject.close();
    }

    @Test
    void testSetCurrentMediaType() {
        assertEquals(0, mfplat.MFCreateMediaType(ppObject).intValue());
        IMFMediaType mediaType = COMLibrary.load(IMFMediaType.class, ppObject.getPointer(0));
        assertEquals(0, mediaType.SetGUID(Mfapi.MF_MT_MAJOR_TYPE, Mfapi.MFMediaType_Audio).intValue());
        assertEquals(0, mediaType.SetGUID(Mfapi.MF_MT_SUBTYPE, Mfapi.MFAudioFormat_PCM).intValue());
        assertEquals(0, reader.SetCurrentMediaType(new DWORD(MF_SOURCE_READER_FIRST_AUDIO_STREAM), null, mediaType).intValue());
        assertEquals(0, mediaType.Release().intValue());
    }

    @Test
    void testGetCurrentMediaType() {
        assertEquals(0, reader.GetCurrentMediaType(new DWORD(MF_SOURCE_READER_FIRST_AUDIO_STREAM), ppObject).intValue());
        IMFMediaType mediaType = COMLibrary.load(IMFMediaType.class, ppObject.getPointer(0));
        try (Memory result = new Memory(16)) {
            assertEquals(0, mediaType.GetGUID(Mfapi.MF_MT_MAJOR_TYPE, result).intValue());
            GuidDef.GUID actual = new GuidDef.GUID();
            actual.useMemory(result.segment);
            actual.read();
            assertEquals(Mfapi.MFMediaType_Audio.toString(), actual.toString());
        }
    }

    @Test
    void testReadSample() {
        try (Memory streamIndex = new Memory(4); Memory streamFlags = new Memory(4); Memory timestamp = new Memory(8)) {
            assertEquals(0, reader.ReadSample(new DWORD(MF_SOURCE_READER_FIRST_AUDIO_STREAM), new DWORD(0), new LPDWORD(streamIndex), new LPDWORD(streamFlags), new PLONGLONG(timestamp), ppObject).intValue());
            assertEquals(0, streamIndex.getInt(0));
            assertEquals(0, streamFlags.getInt(0));
            assertEquals(0, timestamp.getInt(0));
            Pointer sample = ppObject.getPointer(0);
            assertFalse(sample.isNull());
            COMLibrary.load(IMFSample.class, sample).Release();
        }
    }
}