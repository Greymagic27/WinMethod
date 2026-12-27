package io.github.greymagic27.win_method.platform.com;

import io.github.greymagic27.win_method.COMLibrary;
import io.github.greymagic27.win_method.Memory;
import io.github.greymagic27.win_method.platform.MfPlat;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IMFAttributesTest {

    private static final MfPlat mfplat = MfPlat.INSTANCE;
    private Memory ppObject;
    private Memory value;


    @BeforeEach
    void setUp() {
        ppObject = new Memory(8);
        value = new Memory(4);
    }

    @AfterEach
    void tearDown() {
        value.close();
        ppObject.close();
    }

    @Test
    void testGetCount() {
        assertEquals(0, mfplat.MFCreateMediaType(ppObject).intValue());
        IMFMediaType type = COMLibrary.load(IMFMediaType.class , ppObject.getPointer(0));
        value.setInt(0, -1);
        assertEquals(0, type.GetCount(value).intValue());
        assertEquals(0, value.getInt(0));
    }

}