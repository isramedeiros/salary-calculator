package entities;

public class Employee {
    public String name;
    public double salary;
    public double tax;

    public double NetSalary() {
        return salary - tax;
    }

    public double IncreaseSalary(double increase) {
        salary += (salary * increase) / 100;
        return salary - tax;
    }
}
