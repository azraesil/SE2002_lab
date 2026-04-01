interface Printer {
    void print();
}

interface Scanner {
    void scan();
}

interface Fax Machine {
    void fax();
}

class SimplePrinter implements Printer {
    public void print() { System.out.println("Printing..."); }
}

class MultiFunctionPrinter implements Printer, Scanner, FaxMachine {
    public void print() { System.out.println("Printing..."); }
    public void scan() { System.out.println("Scanning..."); }
    public void fax() { System.out.println("Faxing..."); }
}