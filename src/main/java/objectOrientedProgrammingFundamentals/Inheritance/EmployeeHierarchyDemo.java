package objectOrientedProgrammingFundamentals.Inheritance;

/*
Assisted Problem 2: Employee Management System
Create an Employee hierarchy with Manager, Developer, and Intern subclasses, each with
unique attributes and overridden displayDetails().

Hint =>
Keep common fields (name, id, salary) private in Employee, initialize via super(), and extend
displayDetails() using super.displayDetails().

Explanation =>
Demonstrates inheritance, constructor chaining with super(), and polymorphic method overriding
across distinct employee roles.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
public class EmployeeHierarchyDemo {
    static class Employee {
        private String name;
        private int id;
        private double salary;

        public Employee(String name, int id, double salary) {
            this.name = name;
            this.id = id;
            this.salary = Math.max(0.0, salary);
        }

        public String getName() { return name; }
        public int getId() { return id; }
        public double getSalary() { return salary; }

        public void displayDetails() {
            System.out.printf("ID: %d | Name: %s | Salary: %.2f", id, name, salary);
        }
    }

    static class Manager extends Employee {
        private int teamSize;

        public Manager(String name, int id, double salary, int teamSize) {
            super(name, id, salary);
            this.teamSize = Math.max(0, teamSize);
        }

        @Override
        public void displayDetails() {
            super.displayDetails();
            System.out.println(" | Role: Manager | Team Size: " + teamSize);
        }
    }

    static class Developer extends Employee {
        private String programmingLanguage;

        public Developer(String name, int id, double salary, String programmingLanguage) {
            super(name, id, salary);
            this.programmingLanguage = programmingLanguage;
        }

        @Override
        public void displayDetails() {
            super.displayDetails();
            System.out.println(" | Role: Developer | Language: " + programmingLanguage);
        }
    }

    static class Intern extends Employee {
        private int durationMonths;

        public Intern(String name, int id, double salary, int durationMonths) {
            super(name, id, salary);
            this.durationMonths = Math.max(1, durationMonths);
        }

        @Override
        public void displayDetails() {
            super.displayDetails();
            System.out.println(" | Role: Intern | Duration: " + durationMonths + " months");
        }
    }

    public static void main(String[] args) {
        Employee[] staff = {
                new Manager("Aarav", 101, 120000.0, 8),
                new Developer("Diya", 102, 85000.0, "Java"),
                new Intern("Rohan", 103, 18000.0, 6)
        };

        for (Employee emp : staff) {
            emp.displayDetails();
        }
    }
}
