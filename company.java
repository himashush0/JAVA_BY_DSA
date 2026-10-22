class Person {
    String name;
    Person(String name) {
        this.name = name;
    }
}

class Employee extends Person {
    int employeeId;
    Employee(String name, int employeeId) {
        super(name);
        this.employeeId = employeeId;
    }
}

class Manager extends Employee {
    String department;

    Manager(String name, int employeeId, String department) {
        super(name, employeeId);
        this.department = department;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Department: " + department);
    }
}

public class company {
    public static void main(String[] args) {
        Manager m = new Manager("Himanshu kumar", 23001, "Software Testing");
        m.display();
    }
}
