package objectOrientedProgrammingFundamentals.JavaConstructors.AccessModifiers;

/*
Access Modifiers - 4. Employee Records
Employee with public employeeID, protected department, private salary; salary update method
and Manager subclass.

Hint =>
Expose salary changes via a public setter/raise method while keeping salary private.

Explanation =>
Demonstrates access modifier boundaries across Employee and Manager.

* Author: Swara Bhavsar
* Date: 26-12-2026
*/
public class EmployeeRecordsAccessDemo {
    static class Employee {
        public int employeeID;
        protected String department;
        private double salary;

        public Employee(int employeeID, String department, double salary) {
            this.employeeID = employeeID;
            this.department = department;
            setSalary(salary);
        }

        public double getSalary() { return salary; }
        public void setSalary(double salary) {
            if (salary < 0.0) {
                throw new IllegalArgumentException("Salary cannot be negative.");
            }
            this.salary = salary;
        }
    }

    static class Manager extends Employee {
        public Manager(int employeeID, String department, double salary) {
            super(employeeID, department, salary);
        }

        public void displayManager() {
            System.out.printf("Mgr #%d | Dept: %s | Salary: %.2f%n",
                    employeeID, department, getSalary());
        }
    }

    public static void main(String[] args) {
        Manager mgr = new Manager(305, "Engineering", 125000.0);
        mgr.setSalary(135000.0);
        mgr.displayManager();
    }
}

