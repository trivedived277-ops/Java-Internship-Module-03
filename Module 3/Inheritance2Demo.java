// Parent class (superclass)
class Animal {

    void eat() {
        System.out.println("This animal is eating.");
    }

    void sleep() {
        System.out.println("This animal is sleeping.");
    }
}

// Child class 1: Dog inherits eat() and sleep() from Animal
class Dog extends Animal {

    void bark() {
        System.out.println("Dog says: Woof! Woof!");
    }
}

// Child class 2 (the challenge): Cat also inherits from Animal
class Cat extends Animal {

    // Cat's own method, not available to Dog or Animal
    void meow() {
        System.out.println("Cat says: Meow!");
    }
}

public class Inheritance2Demo {

    public static void main(String[] args) {

        Dog dog = new Dog();
        System.out.println("=== Dog ===");
        dog.eat();     // inherited from Animal
        dog.sleep();   // inherited from Animal
        dog.bark();    // Dog's own method

        Cat cat = new Cat();
        System.out.println("\n=== Cat ===");
        cat.eat();     // inherited from Animal
        cat.sleep();   // inherited from Animal
        cat.meow();    // Cat's own method
    }
}