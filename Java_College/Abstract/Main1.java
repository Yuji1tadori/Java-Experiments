package Java.Work.Java_College.Abstract;

abstract class Shape {
    abstract double getArea();
}

class Rectangle extends Shape {
    double length, width;
    Rectangle(double l, double w) {
        length = l; width = w;
    }
    double getArea() {
        return length * width;
    }
}

class Circle extends Shape {
    double radius;
    Circle(double r) {
        radius = r;
    }
    double getArea() {
        return Math.PI * radius * radius;
    }
}

public class Main1 {
    public static void main(String[] args) {
        Shape s1 = new Rectangle(5, 3);
        Shape s2 = new Circle(4);

        System.out.println("Rectangle area: " + s1.getArea());
        System.out.println("Circle area: " + s2.getArea());
    }
}