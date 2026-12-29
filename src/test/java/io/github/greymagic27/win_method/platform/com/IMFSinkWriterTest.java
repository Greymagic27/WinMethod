package io.github.greymagic27.win_method.platform.com;

import io.github.greymagic27.win_method.COMLibrary;
import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.Memory;
import io.github.greymagic27.win_method.WinDef.LPDWORD;
import io.github.greymagic27.win_method.WinDef.ULONG;
import io.github.greymagic27.win_method.WinNT.LPCWSTR;
import io.github.greymagic27.win_method.WinNT.PLONGLONG;
import io.github.greymagic27.win_method.platform.MfPlat;
import io.github.greymagic27.win_method.platform.MfReadWrite;
import io.github.greymagic27.win_method.types.Mfapi;
import java.net.URISyntaxException;
import java.nio.file.Path;
import java.util.Objects;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static io.github.greymagic27.win_method.types.MfReadWrite.MF_SOURCE_READER_FIRST_AUDIO_STREAM;
import static org.junit.jupiter.api.Assertions.assertEquals;

class IMFSinkWriterTest {

    private static final MfPlat mfplat = MfPlat.INSTANCE;
    @TempDir
    private Path tempDir;
    private Memory ppObject;
    private IMFSourceReader reader;
    private IMFMediaType type;
    private IMFSinkWriter writer;

    @BeforeEach
    void setUp() throws URISyntaxException {
        ppObject = new Memory(8);
        assertEquals(0, mfplat.MFStartup(new ULONG(Mfapi.MF_VERSION), new DWORD(0)).intValue());
        Path wav = Path.of(Objects.requireNonNull(getClass().getResource("/test.wav")).toURI());
        assertEquals(0, MfReadWrite.INSTANCE.MFCreateSourceReaderFromURL(new LPCWSTR(wav.toAbsolutePath().toString()), null, ppObject).intValue());
        reader = COMLibrary.load(IMFSourceReader.class, ppObject.getPointer(0));
        assertEquals(0, reader.GetCurrentMediaType(new DWORD(MF_SOURCE_READER_FIRST_AUDIO_STREAM), ppObject).intValue());
        type = COMLibrary.load(IMFMediaType.class, ppObject.getPointer(0));
        LPCWSTR output = new LPCWSTR(tempDir.resolve("output.wav").toString());
        assertEquals(0, MfReadWrite.INSTANCE.MFCreateSinkWriterFromURL(output, null, null, ppObject).intValue());
        writer = COMLibrary.load(IMFSinkWriter.class, ppObject.getPointer(0));
    }

    @AfterEach
    void tearDown() {
        writer.Release();
        type.Release();
        reader.Release();
        assertEquals(0, mfplat.MFShutdown().intValue());
        ppObject.close();
    }

    @Test
    void testAddStream() {
        try (Memory streamIndex = new Memory(4)) {
            assertEquals(0, writer.AddStream(type, new LPDWORD(streamIndex)).intValue());
            assertEquals(0, streamIndex.getInt(0));
        }
    }

    @Test
    void testSetInputMediaType() {
        try (Memory streamIndex = new Memory(4)) {
            assertEquals(0, writer.AddStream(type, new LPDWORD(streamIndex)).intValue());
            assertEquals(0, writer.SetInputMediaType(new DWORD(streamIndex.getInt(0)), type, null).intValue());
        }
    }

    @Test
    void testBeginWriting() {
        addInputStream();
        assertEquals(0, writer.BeginWriting().intValue());
    }

    @Test
    void testWriteSample() {
        DWORD stream = addInputStream();
        assertEquals(0, writer.BeginWriting().intValue());
        IMFSample sample = readSample();
        assertEquals(0, writer.WriteSample(stream, sample).intValue());
        sample.Release();
    }

    @Test
    void testFinalize() {
        DWORD stream = addInputStream();
        assertEquals(0, writer.BeginWriting().intValue());
        IMFSample sample = readSample();
        assertEquals(0, writer.WriteSample(stream, sample).intValue());
        sample.Release();
        assertEquals(0, writer.Finalize().intValue());
    }

    private @NonNull DWORD addInputStream() {
        try (Memory streamIndex = new Memory(4)) {
            assertEquals(0, writer.AddStream(type, new LPDWORD(streamIndex)).intValue());
            DWORD stream = new DWORD(streamIndex.getInt(0));
            assertEquals(0, writer.SetInputMediaType(stream, type, null).intValue());
            return stream;
        }
    }

    private IMFSample readSample() {
        try (Memory streamIndex = new Memory(4); Memory flags = new Memory(4); Memory time = new Memory(8)) {
            assertEquals(0, reader.ReadSample(new DWORD(MF_SOURCE_READER_FIRST_AUDIO_STREAM), new DWORD(0), new LPDWORD(streamIndex), new LPDWORD(flags), new PLONGLONG(time), ppObject).intValue());
        }
        return COMLibrary.load(IMFSample.class, ppObject.getPointer(0));
    }
}