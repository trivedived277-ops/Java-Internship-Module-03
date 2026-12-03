
class Person {

    String name;

    Person(String name) {
        this.name = name;
    }

    void display() {
        System.out.println("Parent name: " + name);
    }
}

class Student extends Person {

    int rollNumber;

    Student(String name, int rollNumber) {

        super(name);  // Calls parent constructor
        this.rollNumber = rollNumber;
    }

    void display() {

        super.display();  // Calls parent method

        System.out.println("Roll Number: " + rollNumber);
    }
}

public class SuperKeywordDemo {

    public static void main(String[] args) {

        Student s1 = new Student("Ved", 101);

        s1.display();
    }
}
