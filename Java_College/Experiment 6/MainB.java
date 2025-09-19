interface Movable {
    void move();
}

interface Vehicle extends Movable {
    void fuelType();
}

class Car implements Vehicle {
    @Override
    public void move() {
        System.out.println("Car is moving...");
    }

    @Override
    public void fuelType() {
        System.out.println("Car runs on petrol/diesel.");
    }
}

public class MainB {
    public static void main(String[] args) {
        Car car = new Car();
        car.move();       // From Movable
        car.fuelType();   // From Vehicle
    }
}
