
class Car {
    String brand;
    String color;
    int speed;

    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Color: " + color);
        System.out.println("Speed: " + speed + " km/h");
    }
}

public class CarDemo {
    public static void main(String[] args) {

        Car car1 = new Car();

        car1.brand = "BMW";
        car1.color = "Black";
        car1.speed = 220;

        car1.displayDetails();
    }
}
