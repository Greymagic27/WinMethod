package io.github.greymagic27.win_method.WinNT;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class WCharTest {

    @Test
    void testConstructorStoresValue() {
        assertEquals('A', new WCHAR('A').charValue());
        assertEquals('\0', new WCHAR('\0').charValue());
        assertEquals('\uFFFF', new WCHAR('\uFFFF').charValue());
    }

    @Test
    void testUnicodeCharacter() {
        WCHAR wchar = new WCHAR('Ω');
        assertEquals('Ω', wchar.charValue());
        assertEquals("Ω", wchar.toString());
    }

    @Test
    void testToStringContainsValue() {
        assertEquals("A", new WCHAR('A').toString());
    }

    @Test
    void testToStringArrayWithoutNullTerminator() {
        WCHAR[] value = {new WCHAR('H'), new WCHAR('i')};
        assertEquals("Hi", WCHAR.toString(value));
    }

    @Test
    void testToStringArrayStartingWithNullTerminator() {
        WCHAR[] value = {new WCHAR('\0'), new WCHAR('H')};
        assertEquals("", WCHAR.toString(value));
    }

    @Test
    void testToStringEmptyArray() {
        assertEquals("", WCHAR.toString(new WCHAR[0]));
    }
}