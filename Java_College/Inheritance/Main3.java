package Java.Work.Java_College.Inheritance;

class Grandfather {
    void show() {
        System.out.println("Grandfather method");
    }
}

class Father extends Grandfather {
    void display() {
        System.out.println("Father method");
    }
}

class Son extends Father {
    void print() {
        System.out.println("Son method");
    }
}

public class Main3 {
    public static void main(String[] args) {
        Son s = new Son();
        s.show();
        s.display();
        s.print();
    }
}