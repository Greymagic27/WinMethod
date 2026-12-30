#define CINTERFACE
#include <mfidl.h>
#include <mfreadwrite.h>
#include <iostream>

#define PRINT_VTABLE(interface, method) \
    std::cout << #interface "." #method "=" \
              << offsetof(interface##Vtbl, method) / sizeof(void*) \
              << "\n";

int main()
{
    PRINT_VTABLE(IUnknown, Release)
    PRINT_VTABLE(IUnknown, AddRef)
    PRINT_VTABLE(IMFAttributes, GetCount)
    PRINT_VTABLE(IMFAttributes, SetGUID)
    PRINT_VTABLE(IMFAttributes, GetGUID)
    PRINT_VTABLE(IMFAttributes, SetUINT32)
    PRINT_VTABLE(IMFAttributes, GetUINT32)
    PRINT_VTABLE(IMFMediaBuffer, GetMaxLength)
    PRINT_VTABLE(IMFMediaBuffer, Lock)
    PRINT_VTABLE(IMFMediaBuffer, Unlock)
    PRINT_VTABLE(IMFMediaBuffer, SetCurrentLength)
    PRINT_VTABLE(IMFMediaBuffer, GetCurrentLength)
    PRINT_VTABLE(IMFSample, GetBufferCount)
    PRINT_VTABLE(IMFSample, ConvertToContiguousBuffer)
    PRINT_VTABLE(IMFSample, AddBuffer)
    PRINT_VTABLE(IMFSample, SetSampleTime)
    PRINT_VTABLE(IMFSample, SetSampleDuration)
    PRINT_VTABLE(IMFSourceReader, SetCurrentMediaType)
    PRINT_VTABLE(IMFSourceReader, GetCurrentMediaType)
    PRINT_VTABLE(IMFSourceReader, ReadSample)
    PRINT_VTABLE(IMFSinkWriter, BeginWriting)
    PRINT_VTABLE(IMFSinkWriter, WriteSample)
    PRINT_VTABLE(IMFSinkWriter, Finalize)
    PRINT_VTABLE(IMFSinkWriter, AddStream)
    PRINT_VTABLE(IMFSinkWriter, SetInputMediaType)
	return 0;
}
