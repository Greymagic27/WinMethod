#define CINTERFACE
#include <mfobjects.h>
#include <iostream>

#define PRINT_VTABLE(interface, method) \
    std::cout << #interface "." #method "=" \
              << offsetof(interface##Vtbl, method) / sizeof(void*) \
              << "\n";

int main()
{
	return 0;
}
