//3. Using virtual and pure virtual functions implement hierarchy of computer printers

#include <iostream>
using namespace std;

// Base abstract class
class Printer {
public:
    virtual void print() = 0;  // Pure virtual function

    virtual void display() {
        cout << "This is a computer printer." << endl;
    }
};

// Derived class 1
class InkjetPrinter : public Printer {
public:
    void print() override {
        cout << "Inkjet printer prints using ink." << endl;
    }

    void display() override {
        cout << "This is an Inkjet Printer." << endl;
    }
};

// Derived class 2
class LaserPrinter : public Printer {
public:
    void print() override {
        cout << "Laser printer prints using toner." << endl;
    }

    void display() override {
        cout << "This is a Laser Printer." << endl;
    }
};

// Derived class 3
class DotMatrixPrinter : public Printer {
public:
    void print() override {
        cout << "Dot Matrix printer prints using pins." << endl;
    }

    void display() override {
        cout << "This is a Dot Matrix Printer." << endl;
    }
};

int main() {
    InkjetPrinter i;
    LaserPrinter l;
    DotMatrixPrinter d;

    Printer *p;

    p = &i;
    p->display();
    p->print();

    cout << endl;

    p = &l;
    p->display();
    p->print();

    cout << endl;

    p = &d;
    p->display();
    p->print();

    return 0;
}
