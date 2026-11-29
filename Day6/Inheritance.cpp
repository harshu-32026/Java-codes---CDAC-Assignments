 //Design a hierarchy of computer printers. Use multiple inheritance in your hierarchy.
#include <iostream>
using namespace std;

class Printer {
public:
    void printDocument() {
        cout << "Printer is printing a document." << endl;
    }
};

class Scanner {
public:
    void scanDocument() {
        cout << "Scanner is scanning a document." << endl;
    }
};

class InkjetPrinter : public Printer {
public:
    void displayInkjet() {
        cout << "This is an Inkjet Printer." << endl;
    }
};

class LaserPrinter : public Printer {
public:
    void displayLaser() {
        cout << "This is a Laser Printer." << endl;
    }
};

// Multiple inheritance
class AllInOnePrinter : public Printer, public Scanner {
public:
    void displayAllInOne() {
        cout << "This is an All-in-One Printer." << endl;
    }
};

int main() {
    InkjetPrinter i;
    LaserPrinter l;
    AllInOnePrinter a;

    cout << "--- Inkjet Printer ---" << endl;
    i.displayInkjet();
    i.printDocument();

    cout << "\n--- Laser Printer ---" << endl;
    l.displayLaser();
    l.printDocument();

    cout << "\n--- All-in-One Printer ---" << endl;
    a.displayAllInOne();
    a.printDocument();
    a.scanDocument();

    return 0;
}
