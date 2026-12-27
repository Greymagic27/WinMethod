#define CINTERFACE
#include <mfobjects.h>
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
    PRINT_VTABLE(IMFMediaBuffer, GetMaxLength)
    PRINT_VTABLE(IMFSample, GetBufferCount)
	return 0;
}
