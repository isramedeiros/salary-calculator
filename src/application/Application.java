package application;

import java.util.Scanner;
import entities.Employee;

public class Application {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee employee = new Employee();

        System.out.print("Name: ");
        employee.name = sc.nextLine();
        System.out.print("Gross salary: ");
        employee.salary = sc.nextDouble();
        System.out.print("Tax: ");
        employee.tax = sc.nextDouble();

        System.out.printf("Employee: %s%n", employee.name);
        System.out.printf("$ %.2f%n", employee.NetSalary());

        System.out.print("Which percentage to increase salary? ");
        double increase = sc.nextDouble();

        System.out.printf("Updated data: %s" + ", $ %.2f", employee.name, employee.IncreaseSalary(increase));
    }
}
