//4. Implement diamond problem with real life example


#include <iostream>
using namespace std;

class Person {
public:
    int id;

    void getPerson(int i) {
        id = i;
    }

    void displayPerson() {
        cout << "Person ID: " << id << endl;
    }
};

class Student : virtual public Person {
public:
    void study() {
        cout << "Student is studying." << endl;
    }
};

class Employee : virtual public Person {
public:
    void work() {
        cout << "Employee is working." << endl;
    }
};

class WorkingStudent : public Student, public Employee {
public:
    void display() {
        displayPerson();
        study();
        work();
    }
};

int main() {
    WorkingStudent w;

    w.getPerson(101);
    w.display();

    return 0;
}
