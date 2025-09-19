// First interface
interface Readable {
    void read();
}

// Second interface
interface Writable {
    void write();
}

// Child interface extending multiple interfaces
interface Document extends Readable, Writable {
    void print();
}

// Class implementing the child interface
class Report implements Document {
    @Override
    public void read() {
        System.out.println("Reading the report");
    }

    @Override
    public void write() {
        System.out.println("Writing the report");
    }

    @Override
    public void print() {
        System.out.println("Printing the report");
    }
}

public class MainC {
    public static void main(String[] args) {
        Report report = new Report();
        report.read();
        report.write();
        report.print();
    }
}