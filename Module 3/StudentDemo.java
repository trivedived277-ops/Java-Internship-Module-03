
class Student {
    String name;
    int age;
    String branch;

    // Constructor
    Student(String studentName, int studentAge, String studentBranch) {
        name = studentName;
        age = studentAge;
        branch = studentBranch;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Branch: " + branch);
    }
}

public class StudentDemo {
    public static void main(String[] args) {

        Student s1 = new Student("Ved", 19, "Computer Engineering");

        s1.displayDetails();
    }
}
