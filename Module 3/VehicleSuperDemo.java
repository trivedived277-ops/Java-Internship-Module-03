class Vehicle {

    String brand;

    // Parent constructor
    Vehicle(String brand) {
        this.brand = brand;
        System.out.println("Vehicle constructor called");
    }

    void showBrand() {
        System.out.println("Brand : " + brand);
    }
}

class Car extends Vehicle {

    String model;

    Car(String brand, String model) {
        super(brand);          // calls the parent constructor; must be the first statement
        this.model = model;
        System.out.println("Car constructor called");
    }

    void display() {
        super.showBrand();     // calls the parent's method
        System.out.println("Model : " + model);
    }
}

public class VehicleSuperDemo {

    public static void main(String[] args) {

        Car car = new Car("Toyota", "Fortuner");

        System.out.println();
        car.display();
    }
}