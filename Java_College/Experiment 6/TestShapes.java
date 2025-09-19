public class TestShapes {
    public static void main(String[] args) {
        Circle circle = new Circle(5.0);
        System.out.println("Circle Radius: " + circle.getRadius());
        System.out.println("Circle Perimeter: " + circle.getPerimeter());
        System.out.println("Circle Area: " + circle.getArea());

        ResizableCircle resCircle = new ResizableCircle(10.0);
        System.out.println("\nResizableCircle Radius: " + resCircle.getRadius());
        System.out.println("ResizableCircle Perimeter: " + resCircle.getPerimeter());
        System.out.println("ResizableCircle Area: " + resCircle.getArea());

        // Resize by 50%
        resCircle.resize(50);
        System.out.println("\nAfter resizing by 50%:");
        System.out.println("ResizableCircle Radius: " + resCircle.getRadius());
        System.out.println("ResizableCircle Perimeter: " + resCircle.getPerimeter());
        System.out.println("ResizableCircle Area: " + resCircle.getArea());
    }
}