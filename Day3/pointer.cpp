//2. Assignments using pointers, arrays of pointers.


#include <iostream>
using namespace std;

int main() {
    int a[5];
    int *p[5];

    cout << "Enter 5 numbers: ";
    for (int i = 0; i < 5; i++) {
        cin >> a[i];
        p[i] = &a[i];
    }

    cout << "Numbers are: ";
    for (int i = 0; i < 5; i++) {
        cout << *p[i] << " ";
    }

    return 0;
}


