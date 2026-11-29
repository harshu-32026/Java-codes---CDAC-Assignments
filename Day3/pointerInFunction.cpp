//4. Assignments on passing pointers in functions

#include <iostream>
using namespace std;

void swapNumbers(int *p, int *q) {
    int temp = *p;
    *p = *q;
    *q = temp;
}

int main() {
    int a, b;

    cout << "Enter two numbers: ";
    cin >> a >> b;

    swapNumbers(&a, &b);

    cout << "After swapping: " << a << " " << b;

    return 0;
}
