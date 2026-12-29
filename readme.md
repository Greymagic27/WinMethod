[![.github/workflows/gradle.yml](https://github.com/Greymagic27/WinMethod/actions/workflows/gradle.yml/badge.svg)](https://github.com/Greymagic27/WinMethod/actions/workflows/gradle.yml) [![Javadocs](https://github.com/Greymagic27/WinMethod/actions/workflows/javadocs.yml/badge.svg)](https://greymagic27.github.io/WinMethod/) [![CodeQL](https://github.com/Greymagic27/WinMethod/actions/workflows/codeql.yml/badge.svg)](https://github.com/Greymagic27/WinMethod/actions/workflows/codeql.yml) [![Release](https://img.shields.io/maven-central/v/io.github.greymagic27/WinMethod?label=Release)](https://central.sonatype.com/artifact/io.github.greymagic27/WinMethod) [![Snapshot](https://img.shields.io/maven-metadata/v?metadataUrl=https%3A%2F%2Fcentral.sonatype.com%2Frepository%2Fmaven-snapshots%2Fio%2Fgithub%2Fgreymagic27%2FWinMethod%2Fmaven-metadata.xml&label=Snapshot)](https://central.sonatype.com/repository/maven-snapshots/io/github/greymagic27/WinMethod/)

# Information

An implementation of my own JNA like bindings for windows libraries, sticking to the C++ structure as much as possible.

This project is built with Java 27, however should be compatible for all Java versions down to Java 25

# Usage

To use this library in your project, you need to declare it as a dependency.

For Maven, this is done via the pom.xml file. For Gradle, this is done via the build.gradle file.

https://central.sonatype.com/artifact/io.github.greymagic27/WinMethod

# Example code usage
```java
package io.github.greymagic27

public class User32 extends Library {
    
    User32 INSTANCE = Library.load(User32.class); // You can specify the exact .dll name by doing Library.load(User32.class, "user32.dll")

    int MessageBoxW(HWND hWnd, LPCWSTR lpText, LPCWSTR lpCaption, UINT uType);
}
```

You can then use this in your program as follows:
```java
package io.github.greymagic27

public class RunProgram {
    
    static void main() {
        User32.INSTANCE.MessageBoxW(null, new LPCWSTR("Displayed message"), new LPCWSTR("Title"), new UINT(0));
    }
}
```

## Helpful info for me

https://learn.microsoft.com/en-us/windows/win32/winprog/windows-data-types

Long: 64 Bit

Int: 32 Bit

Short: 16 Bit

Byte: 8 Bit
