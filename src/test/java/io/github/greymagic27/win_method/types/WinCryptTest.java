package io.github.greymagic27.win_method.types;

import io.github.greymagic27.win_method.IntSafe.DWORD;
import io.github.greymagic27.win_method.Pointer;
import java.lang.foreign.MemorySegment;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class WinCryptTest {

    @Test
    void testDataBlob() {
        WinCrypt.DATA_BLOB blob = new WinCrypt.DATA_BLOB();
        assertNotNull(blob.cbData);
        assertNotNull(blob.pbData);
        assertEquals(0, blob.cbData.intValue());
        assertEquals(0, blob.pbData.segment.address());
        blob.cbData = new DWORD(16);
        blob.pbData = new Pointer(MemorySegment.ofAddress(16));
        assertEquals(16, blob.cbData.intValue());
        assertEquals(16, blob.pbData.segment.address());
    }
}