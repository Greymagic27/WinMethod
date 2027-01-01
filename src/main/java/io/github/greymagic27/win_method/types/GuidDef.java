package io.github.greymagic27.win_method.types;

import io.github.greymagic27.win_method.Structure;
import org.jspecify.annotations.NonNull;

/// Values defined in guiddef.h
public interface GuidDef {

    /// A GUID identifies an object such as a COM interfaces, or a COM class object, or a manager entry-point vector (EPV). A GUID is a 128-bit value consisting of one group of 8 hexadecimal digits, followed by three groups of 4 hexadecimal digits each, followed by one group of 12 hexadecimal digits. The following example GUID shows the groupings of hexadecimal digits in a GUID: {@code 6B29FC40-CA47-1067-B31D-00DD010662DA}
    @Structure.AutoFieldOrder
    class GUID extends Structure {
        /// Specifies the first 8 hexadecimal digits of the GUID
        public int Data1;
        /// Specifies the first group of 4 hexadecimal digits
        public short Data2;
        /// Specifies the second group of 4 hexadecimal digits
        public short Data3;
        /// Array of 8 bytes. The first 2 bytes contain the third group of 4 hexadecimal digits. The remaining 6 bytes contain the final 12 hexadecimal digits
        @ArrayLength(8)
        public byte[] Data4;

        public GUID() {

        }

        /// Builds a GUID as a string
        ///
        /// @param guid The GUID to build
        public GUID(@NonNull String guid) {
            String[] parts = guid.replace("{", "").replace("}", "").split("-", -1);
            if (parts.length != 5 || parts[0].length() != 8 || parts[1].length() != 4 || parts[2].length() != 4 || parts[3].length() != 4 || parts[4].length() != 12) throw new IllegalArgumentException("Invalid GUID: " + guid);
            Data1 = Integer.parseUnsignedInt(parts[0], 16);
            Data2 = (short) Integer.parseUnsignedInt(parts[1], 16);
            Data3 = (short) Integer.parseUnsignedInt(parts[2], 16);
            for (int i = 0; i < 2; i++) Data4[i] = (byte) Integer.parseUnsignedInt(parts[3].substring(i * 2, i * 2 + 2), 16);
            for (int i = 0; i < 6; i++) Data4[i + 2] = (byte) Integer.parseUnsignedInt(parts[4].substring(i * 2, i * 2 + 2), 16);
            write();
        }

        /// Returns a GUID as a strig
        @Override
        public String toString() {
            return String.format("%08X-%04X-%04X-%02X%02X-%02X%02X%02X%02X%02X%02X", Data1, Short.toUnsignedInt(Data2), Short.toUnsignedInt(Data3), Byte.toUnsignedInt(Data4[0]), Byte.toUnsignedInt(Data4[1]), Byte.toUnsignedInt(Data4[2]), Byte.toUnsignedInt(Data4[3]), Byte.toUnsignedInt(Data4[4]), Byte.toUnsignedInt(Data4[5]), Byte.toUnsignedInt(Data4[6]), Byte.toUnsignedInt(Data4[7]));
        }
    }
}
