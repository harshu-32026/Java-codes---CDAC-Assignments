//5. Write Date and Time classes that allow you to add, subtract, read and print simple
//dates in dd/mm/yyyy and time in hh:mm:ss formats. Use function overloading in your
//program.



#include <iostream>
#include <iomanip>
using namespace std;

class Date {
    int dd, mm, yyyy;

public:
    void read() {
        cout << "Enter date (dd mm yyyy): ";
        cin >> dd >> mm >> yyyy;
    }

    void print() {
        cout << setfill('0') << setw(2) << dd << "/"
             << setw(2) << mm << "/"
             << setw(4) << yyyy << setfill(' ');
    }

    // Add days to date
    void add(int days) {
        while (days > 0) {
            dd++;

            if (dd > 30) {
                dd = 1;
                mm++;
            }

            if (mm > 12) {
                mm = 1;
                yyyy++;
            }

            days--;
        }
    }

    // Subtract days from date
    void subtract(int days) {
        while (days > 0) {
            dd--;

            if (dd < 1) {
                dd = 30;
                mm--;
            }

            if (mm < 1) {
                mm = 12;
                yyyy--;
            }

            days--;
        }
    }
};

class Time {
    int hh, mm, ss;

public:
    void read() {
        cout << "Enter time (hh mm ss): ";
        cin >> hh >> mm >> ss;
    }

    void print() {
        cout << setfill('0') << setw(2) << hh << ":"
             << setw(2) << mm << ":"
             << setw(2) << ss << setfill(' ');
    }

    // Add seconds to time
    void add(int seconds) {
        ss += seconds;
        mm += ss / 60;
        ss %= 60;

        hh += mm / 60;
        mm %= 60;
        hh %= 24;
    }

    // Subtract seconds from time
    void subtract(int seconds) {
        int total = hh * 3600 + mm * 60 + ss;
        total = (total - seconds % 86400 + 86400) % 86400;

        hh = total / 3600;
        mm = (total % 3600) / 60;
        ss = total % 60;
    }
};

int main() {
    Date d;
    Time t;
    int choice, value;

    do {
        cout << "\n\n===== MENU =====\n";
        cout << "1. Read and display date\n";
        cout << "2. Add days to date\n";
        cout << "3. Subtract days from date\n";
        cout << "4. Read and display time\n";
        cout << "5. Add seconds to time\n";
        cout << "6. Subtract seconds from time\n";
        cout << "7. Exit\n";
        cout << "Enter choice: ";
        cin >> choice;

        switch (choice) {
        case 1:
            d.read();
            cout << "Date: ";
            d.print();
            break;

        case 2:
            cout << "Enter number of days: ";
            cin >> value;
            d.add(value);
            cout << "New date: ";
            d.print();
            break;

        case 3:
            cout << "Enter number of days: ";
            cin >> value;
            d.subtract(value);
            cout << "New date: ";
            d.print();
            break;

        case 4:
            t.read();
            cout << "Time: ";
            t.print();
            break;

        case 5:
            cout << "Enter seconds to add: ";
            cin >> value;
            t.add(value);
            cout << "New time: ";
            t.print();
            break;

        case 6:
            cout << "Enter seconds to subtract: ";
            cin >> value;
            t.subtract(value);
            cout << "New time: ";
            t.print();
            break;

        case 7:
            cout << "Program exited.\n";
            break;

        default:
            cout << "Invalid choice!\n";
        }
    } while (choice != 7);

    return 0;
}
