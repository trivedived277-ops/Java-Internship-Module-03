// Parent class
class Vehicle {

    void start() {
        System.out.println("Vehicle starts");
    }
}

// Child class 1: overrides start()
class Car extends Vehicle {

    @Override
    void start() {
        System.out.println("Car starts with a key");
    }
}

// Child class 2: overrides start()
class Bike extends Vehicle {

    @Override
    void start() {
        System.out.println("Bike starts with a button");
    }
}

public class VehicleDemo {

    public static void main(String[] args) {

        // Parent reference, child objects
        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();

        // Java decides at runtime which start() to run,
        // based on the actual object, not the reference type
        v1.start();   // Car starts with a key
        v2.start();   // Bike starts with a button
    }
}