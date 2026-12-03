
class Employee {

    private int salary = 50000;
    public String name = "Ved";
    protected String department = "Engineering";
    int age = 19; // Default access

    public void displayDetails() {

        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + department);
        System.out.println("Age: " + age);
    }
}

public class AccessModifierDemo {

    public static void main(String[] args) {

        Employee emp = new Employee();

        emp.displayDetails();

        System.out.println(emp.name);

        // Try uncommenting this:
        // System.out.println(emp.salary);
    }
}
