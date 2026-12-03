class Mobile {

    String brand;
    double price;

    // Parameter names match the variable names, so `this` is needed
    Mobile(String brand, double price) {
        this.brand = brand;   // this.brand = the object's variable, brand = the parameter
        this.price = price;
    }

    void display() {
        System.out.println("Brand : " + brand);
        System.out.println("Price : Rs. " + price);
    }
}

public class MobileDemo {

    public static void main(String[] args) {

        Mobile m1 = new Mobile("Samsung", 24999);
        Mobile m2 = new Mobile("OnePlus", 31999.50);

        System.out.println("=== Mobile 1 ===");
        m1.display();

        System.out.println("\n=== Mobile 2 ===");
        m2.display();
    }
}