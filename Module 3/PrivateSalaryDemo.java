class Employee {

    String name;
    private double salary;   // private: only code inside Employee can access it directly

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Public method: the allowed way to see the details
    void displayDetails() {
        System.out.println("Name   : " + name);
        System.out.println("Salary : Rs. " + salary);   // allowed here, we're inside the class
    }
}

public class PrivateSalaryDemo {

    public static void main(String[] args) {

        Employee emp = new Employee("Riya Patel", 45000);

        // 1 & 2. Try accessing salary directly from main().
        // Remove the // from the next line, then compile, to see the error:
        //
        // System.out.println(emp.salary);
        //
        // javac says: error: salary has private access in Employee

        // 3. Access it through displayDetails() instead
        emp.displayDetails();
    }
}