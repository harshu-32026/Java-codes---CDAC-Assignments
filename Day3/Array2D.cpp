
//Write a menu-driven C++ program to perform the following operations on a matrix of
//size (3 X 3).
//1. Accept matrix elements from the user.
//2. Display the matrix.
//3. Calculate the sum of all elements.
//4. Calculate the sum of each row.
//5. Calculate the sum of each column.
//6. Find the largest element.
//7. Find the smallest element.
//8. Subtract the second matrix from the first.
//9. Multiply two matrices.
//10. Exit.

#include <iostream>
using namespace std;

class Matrix {
private:
    int a[3][3];

public:
    // 1. Accept matrix elements
    void accept() {
        cout << "Enter 9 elements:\n";

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                cin >> a[i][j];
            }
        }
    }

    // 2. Display matrix
    void display() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                cout << a[i][j] << "\t";
            }
            cout << endl;
        }
    }

    // 3. Sum of all elements
    void sumAll() {
        int sum = 0;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                sum += a[i][j];
            }
        }

        cout << "Sum of all elements = " << sum << endl;
    }

    // 4. Sum of each row
    void rowSum() {
        for (int i = 0; i < 3; i++) {
            int sum = 0;

            for (int j = 0; j < 3; j++) {
                sum += a[i][j];
            }

            cout << "Sum of row " << i + 1
                 << " = " << sum << endl;
        }
    }

    // 5. Sum of each column
    void columnSum() {
        for (int j = 0; j < 3; j++) {
            int sum = 0;

            for (int i = 0; i < 3; i++) {
                sum += a[i][j];
            }

            cout << "Sum of column " << j + 1
                 << " = " << sum << endl;
        }
    }

    // 6. Largest element
    void largest() {
        int max = a[0][0];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (a[i][j] > max) {
                    max = a[i][j];
                }
            }
        }

        cout << "Largest element = " << max << endl;
    }

    // 7. Smallest element
    void smallest() {
        int min = a[0][0];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (a[i][j] < min) {
                    min = a[i][j];
                }
            }
        }

        cout << "Smallest element = " << min << endl;
    }

    // 8. Subtract second matrix from first
    void subtract() {
        int b[3][3], result[3][3];

        cout << "Enter elements of second matrix:\n";

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                cin >> b[i][j];
            }
        }

        cout << "First matrix - Second matrix:\n";

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                result[i][j] = a[i][j] - b[i][j];
                cout << result[i][j] << "\t";
            }
            cout << endl;
        }
    }

    // 9. Multiply two matrices
    void multiply() {
        int b[3][3], result[3][3] = {0};

        cout << "Enter elements of second matrix:\n";

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                cin >> b[i][j];
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 3; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        cout << "Multiplication of matrices:\n";

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                cout << result[i][j] << "\t";
            }
            cout << endl;
        }
    }
};

int main() {
    Matrix m;
    int choice;
    bool accepted = false;

    do {
        cout << "\n===== MATRIX MENU =====\n";
        cout << "1. Accept matrix elements\n";
        cout << "2. Display matrix\n";
        cout << "3. Sum of all elements\n";
        cout << "4. Sum of each row\n";
        cout << "5. Sum of each column\n";
        cout << "6. Find largest element\n";
        cout << "7. Find smallest element\n";
        cout << "8. Subtract two matrices\n";
        cout << "9. Multiply two matrices\n";
        cout << "10. Exit\n";
        cout << "Enter your choice: ";
        cin >> choice;

        if (choice == 1) {
            m.accept();
            accepted = true;
        }
        else if (choice >= 2 && choice <= 9 && !accepted) {
            cout << "Please accept the first matrix using option 1.\n";
        }
        else {
            switch (choice) {
                case 2:
                    m.display();
                    break;

                case 3:
                    m.sumAll();
                    break;

                case 4:
                    m.rowSum();
                    break;

                case 5:
                    m.columnSum();
                    break;

                case 6:
                    m.largest();
                    break;

                case 7:
                    m.smallest();
                    break;

                case 8:
                    m.subtract();
                    break;

                case 9:
                    m.multiply();
                    break;

                case 10:
                    cout << "Program exited successfully.\n";
                    break;

                default:
                    cout << "Invalid choice. Please try again.\n";
            }
        }

    } while (choice != 10);

    return 0;
}

