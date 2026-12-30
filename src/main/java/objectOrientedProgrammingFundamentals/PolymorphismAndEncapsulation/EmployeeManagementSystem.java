package objectOrientedProgrammingFundamentals.PolymorphismAndEncapsulation;

/*
1. Employee Management System
Abstract class Employee with FullTimeEmployee and PartTimeEmployee subclasses,
Department interface, encapsulation, and polymorphic processing.

Hint =>
Use private fields with getters/setters, implement calculateSalary() in subclasses,
and process a List<Employee> polymorphically.

Explanation =>
Demonstrates encapsulation, abstract classes, interfaces, and runtime polymorphism
across full-time and part-time employees.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
import java.util.List;

public class EmployeeManagementSystem {
    interface Department {
        void assignDepartment(String departmentName);
        String getDepartmentDetails();
    }

    static abstract class Employee implements Department {
        private final String employeeId;
        private String name;
        private double baseSalary;
        private String departmentName = "Unassigned";

        public Employee(String employeeId, String name, double baseSalary) {
            this.employeeId = employeeId;
            this.name = name;
            setBaseSalary(baseSalary);
        }

        public String getEmployeeId() { return employeeId; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public double getBaseSalary() { return baseSalary; }
        public void setBaseSalary(double baseSalary) {
            if (baseSalary < 0.0) {
                throw new IllegalArgumentException("Base salary cannot be negative.");
            }
            this.baseSalary = baseSalary;
        }

        @Override
        public void assignDepartment(String departmentName) {
            this.departmentName = departmentName;
        }

        @Override
        public String getDepartmentDetails() {
            return departmentName;
        }

        public abstract double calculateSalary();

        public void displayDetails() {
            System.out.printf("ID: %s | Name: %s | Dept: %s | Salary: %.2f%n",
                    employeeId, name, getDepartmentDetails(), calculateSalary());
        }
    }

    static class FullTimeEmployee extends Employee {
        private double bonus;

        public FullTimeEmployee(String employeeId, String name, double baseSalary, double bonus) {
            super(employeeId, name, baseSalary);
            this.bonus = Math.max(0.0, bonus);
        }

        @Override
        public double calculateSalary() {
            return getBaseSalary() + bonus;
        }
    }

    static class PartTimeEmployee extends Employee {
        private int hoursWorked;
        private double hourlyRate;

        public PartTimeEmployee(String employeeId, String name, double baseSalary,
                                int hoursWorked, double hourlyRate) {
            super(employeeId, name, baseSalary);
            this.hoursWorked = Math.max(0, hoursWorked);
            this.hourlyRate = Math.max(0.0, hourlyRate);
        }

        @Override
        public double calculateSalary() {
            return getBaseSalary() + (hoursWorked * hourlyRate);
        }
    }

    public static void processEmployees(List<Employee> employees) {
        for (Employee emp : employees) {
            emp.displayDetails();
        }
    }

    public static void main(String[] args) {
        FullTimeEmployee fte = new FullTimeEmployee("E101", "Aarav", 60000.0, 10000.0);
        fte.assignDepartment("Engineering");

        PartTimeEmployee pte = new PartTimeEmployee("E102", "Diya", 10000.0, 40, 500.0);
        pte.assignDepartment("Support");

        processEmployees(List.of(fte, pte));
    }
}
