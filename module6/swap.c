#include <stdio.h>

void swap(int *a, int *b) {
    int temp = *a;
    *a = *b;
    *b = temp;
}

/* broken_swap takes int values instead of int pointers, so it receives copies
   of the caller's arguments rather than their memory addresses; swapping local
   copies leaves the original variables in main unchanged. */
void broken_swap(int a, int b) {
    int temp = a;
    a = b;
    b = temp;
}

int main(void) {
    int x = 10;
    int y = 20;

    printf("Before swap: x=%d, y=%d\n", x, y);
    swap(&x, &y);
    printf("After swap: x=%d, y=%d\n", x, y);

    broken_swap(x, y);
    printf("After broken_swap: x=%d, y=%d\n", x, y);

    return 0;
}