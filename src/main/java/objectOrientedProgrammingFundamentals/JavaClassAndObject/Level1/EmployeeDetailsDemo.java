package objectOrientedProgrammingFundamentals.JavaClassAndObject.Level1;

/*
Level 1 - 1. Program to Display Employee Details
Create an Employee class with attributes name, id, and salary. Add a method to display the details.

Hint =>
Define private fields (name, id, salary), a constructor to initialize them, getters/setters,
and a displayDetails() method.

Explanation =>
Encapsulates employee attributes in EmployeeRecord and demonstrates object instantiation and
formatted output from main().

* Author: Swara Bhavsar
* Date: 24-12-2026
*/
// Main container for Employee Details demonstration
public class EmployeeDetailsDemo {
    // Encapsulated Employee model
    static class Employee {
        private String name; // Employee full name
        private int id; // Employee identifier
        private double salary; // Monthly or annual salary

        // Initialize employee attributes
        public Employee(String name, int id, double salary) {
            this.name = name; // Assign name
            this.id = id; // Assign id
            this.salary = salary; // Assign salary
        }

        public String getName() { return name; } // Read name
        public void setName(String name) { this.name = name; } // Update name
        public int getId() { return id; } // Read id
        public void setId(int id) { this.id = id; } // Update id
        public double getSalary() { return salary; } // Read salary
        public void setSalary(double salary) { this.salary = salary; } // Update salary

        // Display employee details
        public void displayDetails() {
            System.out.println("Employee ID    : " + id); // Print id
            System.out.println("Employee Name  : " + name); // Print name
            System.out.printf("Employee Salary: %.2f%n", salary); // Print formatted salary
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Employee emp1 = new Employee("Aarav Mehta", 101, 65000.0); // Create sample employee
        emp1.displayDetails(); // Display details
    }
}