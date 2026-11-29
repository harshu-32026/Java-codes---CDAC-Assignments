
#include <iostream>
using namespace std;

class Matrix
{
private:
    int a[3][3];

public:
    // 1. Accept matrix elements
    void accept()
    {
        cout << "Enter 9 matrix elements:\n";

        for (int i = 0; i < 3; i++)
        {
            for (int j = 0; j < 3; j++)
            {
                cin >> a[i][j];
            }
        }
    }

    // Display matrix
    void display()
    {
        for (int i = 0; i < 3; i++)
        {
            for (int j = 0; j < 3; j++)
            {
                cout << a[i][j] << "\t";
            }
            cout << endl;
        }
    }

    // 2. Display main diagonal
    void diagonal()
    {
        cout << "Main diagonal elements: ";
        for (int i = 0; i < 3; i++)
        {
            cout << a[i][i] << " ";
        }
        cout << endl;
    }

    // 3. Sum of main diagonal
    void diagonalSum()
    {
        int sum = 0;

        for (int i = 0; i < 3; i++)
        {
            sum += a[i][i];
        }

        cout << "Sum of main diagonal = " << sum << endl;
    }

    // 4. Transpose of matrix
    void transpose()
    {
        cout << "Transpose of matrix:\n";

        for (int i = 0; i < 3; i++)
        {
            for (int j = 0; j < 3; j++)
            {
                cout << a[j][i] << "\t";
            }
            cout << endl;
        }
    }

    // 5. Check identity matrix
    void identity()
    {
        bool flag = true;

        for (int i = 0; i < 3; i++)
        {
            for (int j = 0; j < 3; j++)
            {
                if (i == j && a[i][j] != 1)
                {
                    flag = false;
                }
                if (i != j && a[i][j] != 0)
                {
                    flag = false;
                }
            }
        }

        if (flag)
            cout << "It is an identity matrix.\n";
        else
            cout << "It is not an identity matrix.\n";
    }

    // 6. Check symmetric matrix
    void symmetric()
    {
        bool flag = true;

        for (int i = 0; i < 3; i++)
        {
            for (int j = 0; j < 3; j++)
            {
                if (a[i][j] != a[j][i])
                {
                    flag = false;
                }
            }
        }

        if (flag)
            cout << "It is a symmetric matrix.\n";
        else
            cout << "It is not a symmetric matrix.\n";
    }

    // 7. Count positive, negative and zero elements
    void countElements()
    {
        int positive = 0, negative = 0, zero = 0;

        for (int i = 0; i < 3; i++)
        {
            for (int j = 0; j < 3; j++)
            {
                if (a[i][j] > 0)
                    positive++;
                else if (a[i][j] < 0)
                    negative++;
                else
                    zero++;
            }
        }

        cout << "Positive elements = " << positive << endl;
        cout << "Negative elements = " << negative << endl;
        cout << "Zero elements = " << zero << endl;
    }

    // 8. Search for an element
    void searchElement()
    {
        int key;
        bool found = false;

        cout << "Enter element to search: ";
        cin >> key;

        for (int i = 0; i < 3; i++)
        {
            for (int j = 0; j < 3; j++)
            {
                if (a[i][j] == key)
                {
                    cout << "Element found at position ("
                         << i + 1 << ", " << j + 1 << ")\n";
                    found = true;
                }
            }
        }

        if (!found)
            cout << "Element not found.\n";
    }

    // 9. Replace element at a given position
    void replaceElement()
    {
        int row, col, value;

        cout << "Enter row and column (1-3): ";
        cin >> row >> col;

        if (row < 1 || row > 3 || col < 1 || col > 3)
        {
            cout << "Invalid position.\n";
            return;
        }

        cout << "Enter new value: ";
        cin >> value;

        a[row - 1][col - 1] = value;

        cout << "Element replaced successfully.\n";
        display();
    }

    // 10. Interchange first and third rows
    void interchangeRows()
    {
        for (int j = 0; j < 3; j++)
        {
            int temp = a[0][j];
            a[0][j] = a[2][j];
            a[2][j] = temp;
        }

        cout << "First and third rows interchanged.\n";
        display();
    }

    // 11. Interchange first and third columns
    void interchangeColumns()
    {
        for (int i = 0; i < 3; i++)
        {
            int temp = a[i][0];
            a[i][0] = a[i][2];
            a[i][2] = temp;
        }

        cout << "First and third columns interchanged.\n";
        display();
    }
};

int main()
{
    Matrix m;
    int choice;
    bool accepted = false;

    do
    {
        cout << "\n===== MATRIX MENU =====\n";
        cout << "1. Accept matrix elements\n";
        cout << "2. Display main diagonal elements\n";
        cout << "3. Sum of main diagonal elements\n";
        cout << "4. Transpose of matrix\n";
        cout << "5. Check identity matrix\n";
        cout << "6. Check symmetric matrix\n";
        cout << "7. Count positive, negative and zero elements\n";
        cout << "8. Search for an element\n";
        cout << "9. Replace an element\n";
        cout << "10. Interchange first and third rows\n";
        cout << "11. Interchange first and third columns\n";
        cout << "12. Exit\n";
        cout << "Enter your choice: ";
        cin >> choice;

        if (choice == 1)
        {
            m.accept();
            accepted = true;
        }
        else if (choice >= 2 && choice <= 11 && !accepted)
        {
            cout << "Please accept the matrix first (Option 1).\n";
        }
        else
        {
            switch (choice)
            {
            case 2:
                m.diagonal();
                break;

            case 3:
                m.diagonalSum();
                break;

            case 4:
                m.transpose();
                break;

            case 5:
                m.identity();
                break;

            case 6:
                m.symmetric();
                break;

            case 7:
                m.countElements();
                break;

            case 8:
                m.searchElement();
                break;

            case 9:
                m.replaceElement();
                break;

            case 10:
                m.interchangeRows();
                break;

            case 11:
                m.interchangeColumns();
                break;

            case 12:
                cout << "Program exited successfully.\n";
                break;

            default:
                cout << "Invalid choice. Please try again.\n";
            }
        }

    } while (choice != 12);

    return 0;
}
