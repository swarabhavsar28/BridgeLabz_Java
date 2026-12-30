package objectOrientedProgrammingFundamentals.StaticFinalKeywords;

/*
Sample Program 3: Employee Management System
Demonstrate static companyName & displayTotalEmployees(), this in constructor, final id,
and instanceof check before displaying details.

Hint =>
Increment totalEmployees in the constructor, keep id final, and guard output with instanceof.

Explanation =>
Models an Employee with shared company state, immutable ID, and safe instanceof reporting.

* Author: Swara Bhavsar
* Date: 29-12-2026
*/
public class EmployeeManagementDemo {
    static class Employee {
        private static String companyName = "BridgeLabz Solutions";
        private static int totalEmployees = 0;

        private final int id;
        private String name;
        private String designation;

        public Employee(String name, int id, String designation) {
            this.name = name;
            this.id = id;
            this.designation = designation;
            totalEmployees++;
        }

        public static void displayTotalEmployees() {
            System.out.println("Company: " + companyName + " | Total Employees: " + totalEmployees);
        }

        public static void displayIfEmployee(Object candidate) {
            if (candidate instanceof Employee emp) {
                System.out.printf("ID: %d | Name: %s | Designation: %s%n",
                        emp.id, emp.name, emp.designation);
            } else {
                System.out.println("Object is not an Employee instance.");
            }
        }
    }

    public static void main(String[] args) {
        Employee emp = new Employee("Diya", 204, "Software Engineer");
        Employee.displayIfEmployee(emp);
        Employee.displayTotalEmployees();
    }
}
