//Write a student class and use it in your program. Store the data of 10 students and display
//the sorted data according to their roll numbers, dates of birth, and total marks.



#include <iostream>
#include <string>
using namespace std;

class Student {
public:
    int rollNo;
    string name;
    string dob;       // Format: YYYY-MM-DD
    float totalMarks;

    void accept() {
        cout << "Enter roll number: ";
        cin >> rollNo;

        cout << "Enter name: ";
        cin >> name;

        cout << "Enter date of birth (YYYY-MM-DD): ";
        cin >> dob;

        cout << "Enter total marks: ";
        cin >> totalMarks;
    }

    void display() {
        cout << rollNo << "\t"
             << name << "\t"
             << dob << "\t\t\t"
             << totalMarks << endl;
    }
};

int main() {
    Student s[10], temp;

    cout << "Enter details of 10 students:\n";

    for (int i = 0; i < 10; i++) {
        cout << "\nStudent " << i + 1 << ":\n";
        s[i].accept();
    }

    // Sort by roll number (ascending)
    for (int i = 0; i < 9; i++) {
        for (int j = 0; j < 9 - i; j++) {
            if (s[j].rollNo > s[j + 1].rollNo) {
                temp = s[j];
                s[j] = s[j + 1];
                s[j + 1] = temp;
            }
        }
    }

    cout << "\nSorted by Roll Number:\n";
    cout << "Roll\tName\tDOB\t\tMarks\n";
    for (int i = 0; i < 10; i++) {
        s[i].display();
    }

    // Sort by date of birth (oldest first)
    for (int i = 0; i < 9; i++) {
        for (int j = 0; j < 9 - i; j++) {
            if (s[j].dob > s[j + 1].dob) {
                temp = s[j];
                s[j] = s[j + 1];
                s[j + 1] = temp;
            }
        }
    }

    cout << "\nSorted by Date of Birth (Oldest First):\n";
    cout << "Roll\tName\tDOB\t\tMarks\n";
    for (int i = 0; i < 10; i++) {
        s[i].display();
    }

    // Sort by total marks (descending)
    for (int i = 0; i < 9; i++) {
        for (int j = 0; j < 9 - i; j++) {
            if (s[j].totalMarks < s[j + 1].totalMarks) {
                temp = s[j];
                s[j] = s[j + 1];
                s[j + 1] = temp;
            }
        }
    }

    cout << "\nSorted by Total Marks (Highest First):\n";
    cout << "Roll\tName\tDOB\t\tMarks\n";
    for (int i = 0; i < 10; i++) {
        s[i].display();
    }

    return 0;
}
