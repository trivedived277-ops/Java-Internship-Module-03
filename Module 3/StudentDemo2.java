class Student {

    // Object's variables
    String name;
    int age;
    String branch;

    // Constructor: same name as the class, no return type
    Student(String name, int age, String branch) {
        // Assigns the received values to this object's variables
        this.name = name;
        this.age = age;
        this.branch = branch;
    }

    void display() {
        System.out.println("Name   : " + name);
        System.out.println("Age    : " + age);
        System.out.println("Branch : " + branch);
    }
}

public class StudentDemo2 {

    public static void main(String[] args) {

        // new Student(...) creates an object and calls the constructor
        Student s1 = new Student("Riya Patel", 19, "Computer Engineering");

        // Challenge: second student with a different name, age and branch
        Student s2 = new Student("Arjun Mehta", 20, "Information Technology");

        System.out.println("=== Student 1 ===");
        s1.display();

        System.out.println("\n=== Student 2 ===");
        s2.display();
    }
}