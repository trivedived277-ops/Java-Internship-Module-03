
class Employee {

    String name;
    int salary;

    Employee(String name, int salary) {

        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("Name: " + this.name);
        System.out.println("Salary: " + this.salary);
    }
}

public class ThisKeywordDemo {

    public static void main(String[] args) {

        Employee e1 = new Employee("Ved", 30000);
        Employee e2 = new Employee("Rahul", 40000);

        e1.display();
        e2.display();
    }
}
