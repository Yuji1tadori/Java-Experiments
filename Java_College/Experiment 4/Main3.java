import java.util.Scanner;

class Area {
    int length, breadth;
    Area(int l, int b) {
        length = l;
        breadth = b;
    }
    int returnArea() {
        return length * breadth;
    }
}
public class Main3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter length of rectangle: ");
        int l = scanner.nextInt();

        System.out.print("Enter breadth of rectangle: ");
        int b = scanner.nextInt();

        Area rect = new Area(l, b);
        System.out.println("Area of rectangle: " + rect.returnArea());

        scanner.close();
    }
}
