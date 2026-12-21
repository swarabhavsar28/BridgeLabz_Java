package JavaMethods.Level3;

/*
11. Create a program to find the bonus of 10 employees based on their years of service as well
as the total bonus amount the 10-year-old company Zara has to pay as a bonus, along with the
old and new salary.

Hint =>
1. Zara gives a 5% bonus for > 5 years of service and a 2% bonus for <= 5 years of service.
2. Create a method using Math.random() to generate 5-digit salaries and years of service in a
   2D array (10 rows, 2 columns: [oldSalary, yearsOfService]).
3. Create a method to compute new salary and bonus from the 2D array and return a new 2D array
   (10 rows, 2 columns: [newSalary, bonus]).
4. Create a method to compute sum of old salary, sum of new salary, and total bonus amount,
   and display all employee records and totals in a tabular format.

Explanation =>
Generates random 5-digit salaries (10000..99999) and service years (0..10) for 10 employees,
applies Zara's bonus rule (5% if service > 5, else 2%), builds the updated salary/bonus 2D
array, aggregates totals, and prints a formatted table.

* Author: Swara Bhavsar
* Date: 21-12-2026
*/

// Main container for Zara employee salary and bonus calculation
public class ZaraEmployeeBonusMethod {

    private static final int EMPLOYEE_COUNT = 10; // Total number of employees
    private static final int MAX_SERVICE_YEARS = 10; // Matches 10-year-old company context

    // Generates a 10x2 array: column 0 = old salary (5-digit), column 1 = years of service (0..10)
    public static double[][] generateSalaryAndServiceData() {
        double[][] data = new double[EMPLOYEE_COUNT][2]; // 10 employees, 2 attributes
        for (int i = 0; i < EMPLOYEE_COUNT; i++) { // Populate data for each employee
            double salary = Math.floor(Math.random() * 90000) + 10000; // 5-digit salary [10000, 99999]
            int yearsOfService = (int) (Math.random() * (MAX_SERVICE_YEARS + 1)); // Service years [0, 10]
            data[i][0] = salary; // Store old salary
            data[i][1] = yearsOfService; // Store years of service
        }
        return data; // Return generated 2D array
    }

    // Calculates new salary and bonus; returns a 10x2 array: [newSalary, bonus]
    public static double[][] calculateNewSalaryAndBonus(double[][] salaryAndService) {
        double[][] updated = new double[salaryAndService.length][2]; // Store new salary and bonus
        for (int i = 0; i < salaryAndService.length; i++) { // Process each employee
            double oldSalary = salaryAndService[i][0]; // Old salary
            int yearsOfService = (int) salaryAndService[i][1]; // Years of service

            double bonusRate = (yearsOfService > 5) ? 0.05 : 0.02; // 5% if > 5 yrs, else 2%
            double bonus = oldSalary * bonusRate; // Bonus amount
            double newSalary = oldSalary + bonus; // Updated salary

            updated[i][0] = newSalary; // Store new salary
            updated[i][1] = bonus; // Store bonus
        }
        return updated; // Return updated 2D array
    }

    // Computes sums (old salary, new salary, total bonus) and displays all records in a table
    public static void displaySummaryTable(double[][] oldData, double[][] updatedData) {
        double totalOldSalary = 0.0; // Sum of old salaries
        double totalNewSalary = 0.0; // Sum of new salaries
        double totalBonus = 0.0; // Sum of bonuses

        System.out.println("Emp | Years | Old Salary | Bonus     | New Salary"); // Table header
        System.out.println("----+-------+------------+-----------+-----------"); // Header separator

        for (int i = 0; i < oldData.length; i++) { // Print each employee row and accumulate totals
            int years = (int) oldData[i][1]; // Service years
            double oldSalary = oldData[i][0]; // Old salary
            double newSalary = updatedData[i][0]; // New salary
            double bonus = updatedData[i][1]; // Bonus

            totalOldSalary += oldSalary; // Accumulate old salary
            totalNewSalary += newSalary; // Accumulate new salary
            totalBonus += bonus; // Accumulate bonus

            System.out.printf("%3d | %5d | %10.2f | %9.2f | %10.2f%n",
                    (i + 1), years, oldSalary, bonus, newSalary); // Formatted employee row
        }

        System.out.println("----+-------+------------+-----------+-----------"); // Footer separator
        System.out.printf("TOTAL       | %10.2f | %9.2f | %10.2f%n",
                totalOldSalary, totalBonus, totalNewSalary); // Totals row
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        double[][] salaryAndService = generateSalaryAndServiceData(); // Generate initial 2D array
        double[][] newSalaryAndBonus = calculateNewSalaryAndBonus(salaryAndService); // Compute bonuses & new salaries
        displaySummaryTable(salaryAndService, newSalaryAndBonus); // Display tabular report
    }
}
