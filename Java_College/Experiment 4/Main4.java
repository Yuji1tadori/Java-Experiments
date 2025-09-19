import java.util.Scanner;
class Complex {
    int real, imag;
    Complex(int r, int i) {
        real = r;
        imag = i;
    }
    Complex add(Complex c) {
        return new Complex(real + c.real, imag + c.imag);
    }
    Complex subtract(Complex c) {
        return new Complex(real - c.real, imag - c.imag);
    }
    Complex multiply(Complex c) {
        int r = real * c.real - imag * c.imag;
        int i = real * c.imag + imag * c.real;
        return new Complex(r, i);
    }
    void display() {
        if (imag >= 0)
            System.out.println(real + " + " + imag + "i");
        else
            System.out.println(real + " - " + (-imag) + "i");
    }
}
public class Main4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter real part of first complex number: ");
        int r1 = scanner.nextInt();
        System.out.print("Enter imaginary part of first complex number: ");
        int i1 = scanner.nextInt();
        System.out.print("Enter real part of second complex number: ");
        int r2 = scanner.nextInt();
        System.out.print("Enter imaginary part of second complex number: ");
        int i2 = scanner.nextInt();
        Complex c1 = new Complex(r1, i1);
        Complex c2 = new Complex(r2, i2);
        System.out.print("Sum: ");
        c1.add(c2).display();
        System.out.print("Difference: ");
        c1.subtract(c2).display();
        System.out.print("Product: ");
        c1.multiply(c2).display();
        scanner.close();
    }
}