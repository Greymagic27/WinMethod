package io.github.greymagic27.win_method.types;

/// Values defined in objbase.h
public interface Objbase {

    /// Initialises the thread for apartment-threaded object concurrency
    int COINIT_APARTMENTTHREADED = 0x2;
    /// Initialises the thread for multithreaded object concurrency
    int COINIT_MULTITHREADED = 0x0;
}
