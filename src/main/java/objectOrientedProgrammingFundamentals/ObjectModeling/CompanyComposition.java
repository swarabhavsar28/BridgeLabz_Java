package objectOrientedProgrammingFundamentals.ObjectModeling;

/*
Assisted Problem 3: Company and Departments (Composition)
Model Company -> Department -> Employee using composition so closing/deleting a Company
clears all its Departments and Employees.

Hint =>
Create Department and Employee instances strictly inside Company/Department and clear them
on shutdown/delete.

Explanation =>
Demonstrates lifecycle ownership (composition) and cascading teardown.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
import java.util.ArrayList;
import java.util.List;

public class CompanyComposition {
    static class Company {
        private final String name;
        private List<Department> departments = new ArrayList<>();

        public Company(String name) {
            this.name = name;
        }

        public Department addDepartment(String deptName) {
            Department dept = new Department(deptName);
            departments.add(dept);
            return dept;
        }

        public void deleteCompany() {
            for (Department dept : departments) {
                dept.clearEmployees();
            }
            departments.clear();
            departments = null;
            System.out.println("Company \"" + name + "\" and all departments/employees removed.");
        }

        public void displayStructure() {
            if (departments == null) {
                System.out.println("Company \"" + name + "\" no longer exists.");
                return;
            }
            System.out.println("Company: " + name);
            for (Department dept : departments) {
                System.out.println("  Dept: " + dept.getName());
                for (Employee emp : dept.getEmployees()) {
                    System.out.println("    - " + emp.getName() + " (" + emp.getRole() + ")");
                }
            }
        }

        static class Department {
            private final String name;
            private final List<Employee> employees = new ArrayList<>();

            Department(String name) {
                this.name = name;
            }

            public String getName() { return name; }
            public List<Employee> getEmployees() { return employees; }

            public void addEmployee(String empName, String role) {
                employees.add(new Employee(empName, role));
            }

            private void clearEmployees() {
                employees.clear();
            }

            static class Employee {
                private final String name;
                private final String role;

                Employee(String name, String role) {
                    this.name = name;
                    this.role = role;
                }

                public String getName() { return name; }
                public String getRole() { return role; }
            }
        }
    }

    public static void main(String[] args) {
        Company corp = new Company("Acme Labs");
        Company.Department eng = corp.addDepartment("Engineering");
        eng.addEmployee("Aarav", "Backend Engineer");
        eng.addEmployee("Diya", "QA Engineer");

        corp.displayStructure();
        corp.deleteCompany();
        corp.displayStructure();
    }
}
