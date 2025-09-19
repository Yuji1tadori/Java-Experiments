package Java.Work.Java_College.Abstract;

abstract class Employee {
    String name;
    int id;

    Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    abstract double calculateSalary();
}

class FullTimeEmployee extends Employee {
    double monthlySalary;

    FullTimeEmployee(String name, int id, double salary) {
        super(name, id);
        this.monthlySalary = salary;
    }

    double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee {
    int hoursWorked;
    double ratePerHour;

    PartTimeEmployee(String name, int id, int hours, double rate) {
        super(name, id);
        this.hoursWorked = hours;
        this.ratePerHour = rate;
    }

    double calculateSalary() {
        return hoursWorked * ratePerHour;
    }
}

public class Main2 {
    public static void main(String[] args) {
        Employee e1 = new FullTimeEmployee("Aman", 101, 30000);
        Employee e2 = new PartTimeEmployee("Ravi", 102, 50, 200);

        System.out.println(e1.name + " Salary: " + e1.calculateSalary());
        System.out.println(e2.name + " Salary: " + e2.calculateSalary());
    }
}