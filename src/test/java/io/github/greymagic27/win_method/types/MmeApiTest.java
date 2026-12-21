package io.github.greymagic27.win_method.types;

import io.github.greymagic27.win_method.BaseTsd.DWORD_PTR;
import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.Memory;
import io.github.greymagic27.win_method.WinDef.WORD;
import io.github.greymagic27.win_method.WinNT.LPSTR;
import io.github.greymagic27.win_method.WinNT.WCHAR;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class MmeApiTest {

    @Test
    void testValues() {
        assertEquals(1, MmeApi.WAVE_FORMAT_PCM);
        assertEquals(0x00000001, MmeApi.WHDR_DONE);
        assertEquals(0x00000002, MmeApi.WHDR_PREPARED);
        assertEquals(-1, MmeApi.WAVE_MAPPER.intValue());
    }

    @Test
    void testWaveFormatEx() {
        MmeApi.WAVEFORMATEX wfx = new MmeApi.WAVEFORMATEX();
        wfx.wFormatTag = new WORD(MmeApi.WAVE_FORMAT_PCM);
        wfx.nChannels = new WORD(2);
        wfx.nSamplesPerSec = new DWORD(44100);
        wfx.nAvgBytesPerSec = new DWORD(176400);
        wfx.nBlockAlign = new WORD(4);
        wfx.wBitsPerSample = new WORD(16);
        wfx.cbSize = new WORD(0);
        assertEquals(MmeApi.WAVE_FORMAT_PCM, wfx.wFormatTag.shortValue());
        assertEquals(2, wfx.nChannels.shortValue());
        assertEquals(44100, wfx.nSamplesPerSec.intValue());
        assertEquals(wfx.nSamplesPerSec.intValue() * wfx.nBlockAlign.shortValue(), wfx.nAvgBytesPerSec.intValue());
        assertEquals(16, wfx.wBitsPerSample.shortValue());
        assertEquals(0, wfx.cbSize.shortValue());
    }

    @Test
    void testWaveHdr() {
        MmeApi.WAVEHDR header = new MmeApi.WAVEHDR();
        try (Memory data = new Memory(4096)) {
            header.lpData = new LPSTR(data.segment);
            header.dwBufferLength = new DWORD(4096);
            header.dwBytesRecorded = new DWORD(1024);
            header.dwUser = new DWORD_PTR(42);
            header.dwFlags = new DWORD(MmeApi.WHDR_PREPARED);
            header.dwLoops = new DWORD(3);
            header.lpNext = null;
            header.reserved = new DWORD_PTR(7);
            assertEquals(data.segment.address(), header.lpData.segment.address());
            assertEquals(4096, header.dwBufferLength.intValue());
            assertEquals(1024, header.dwBytesRecorded.intValue());
            assertEquals(42, header.dwUser.longValue());
            assertNotEquals(0, header.dwFlags.intValue() & MmeApi.WHDR_PREPARED);
            assertEquals(0, header.dwFlags.intValue() & MmeApi.WHDR_DONE);
            header.dwFlags = new DWORD(header.dwFlags.intValue() | MmeApi.WHDR_DONE);
            assertEquals(MmeApi.WHDR_PREPARED | MmeApi.WHDR_DONE, header.dwFlags.intValue());
            assertEquals(3, header.dwLoops.intValue());
            assertNull(header.lpNext);
            assertEquals(7, header.reserved.longValue());
        }
    }

    @Test
    void testWaveOutCaps() {
        MmeApi.WAVEOUTCAPSW caps = new MmeApi.WAVEOUTCAPSW();
        caps.wMid = new WORD(1);
        caps.wPid = new WORD(2);
        caps.vDriverVersion = new MmSysCom.MMVERSION(0x0102);
        caps.szPname = new WCHAR[MmSysCom.MAXPNAMELEN];
        caps.szPname[0] = new WCHAR('T');
        caps.szPname[1] = new WCHAR('e');
        caps.szPname[2] = new WCHAR('s');
        caps.szPname[3] = new WCHAR('t');
        caps.dwFormats = new DWORD(MmeApi.WAVE_FORMAT_PCM);
        caps.wChannels = new WORD(2);
        caps.wReserved1 = new WORD(0);
        caps.dwSupport = new DWORD(0x00000001);
        assertEquals(84, caps.size());
        assertEquals(1, caps.wMid.shortValue());
        assertEquals(2, caps.wPid.shortValue());
        assertEquals(0x0102, caps.vDriverVersion.intValue());
        assertEquals('T', caps.szPname[0].charValue());
        assertEquals('e', caps.szPname[1].charValue());
        assertEquals('s', caps.szPname[2].charValue());
        assertEquals('t', caps.szPname[3].charValue());
        assertEquals(MmeApi.WAVE_FORMAT_PCM, caps.dwFormats.intValue());
        assertEquals(2, caps.wChannels.shortValue());
        assertEquals(0, caps.wReserved1.shortValue());
        assertEquals(1, caps.dwSupport.intValue());
    }
}