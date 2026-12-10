abstract class Employee {
    static int count = 0;
    String name;
    double basic;

    Employee(String name, double basic) {
        this.name = name;
        this.basic = basic;
        count++;
    }

    abstract double calculateSalary();

    void display() {
        System.out.println(name + " Salary: " + calculateSalary());
    }
}

class Manager extends Employee {
    Manager(String name, double basic) {
        super(name, basic);
    }

    double calculateSalary() {
        return basic + basic * 0.20; // 20% allowance
    }
}

class Developer extends Employee {
    Developer(String name, double basic) {
        super(name, basic);
    }

    double calculateSalary() {
        return basic + basic * 0.10; // 10% bonus
    }
}

public class Program3 {
    public static void main(String[] args) {
        Employee[] emp = new Employee[2];
        emp[0] = new Manager("Ravi", 50000);
        emp[1] = new Developer("Priya", 40000);
        for (Employee e : emp) {
            e.display(); // calculateSalary() called via superclass reference
        }
        System.out.println("Total employees: " + Employee.count);
    }
}
