package JavaArrays.Level2;

/*
1. Create a program to find the bonus of 10 employees based on their years of service and the total bonus amount the company Zara has to pay, along with the old and new salary.
Hint =>
1. Zara decides to give a bonus of 5% to employees whose year of service is more than 5 years or 2% if less than 5 years
2. Define a double array to save salary and years of service for each of the 10 employees
3. Also define a double array to save the new salary and the bonus amount as well as variables to save the total bonus, total old salary, and new salary
4. Define a loop to take input from the user. If salary or year of service is an invalid number then ask the use to enter again. Note in this case you will have to decrement the index counter
5. Define another loop to calculate the bonus of 10 employees based on their years of service. Save the bonus in the array, compute the new salary, and save in the array. Also, the total bonus and total old and new salary can be calculated in the loop
6. Print the total bonus payout as well as the total old and new salary of all the employees

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class ZaraEmployeeBonus {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        int employeeCount = 10; // Total number of employees to process
        double[] salaries = new double[employeeCount]; // Store each employee's old salary
        double[] yearsOfService = new double[employeeCount]; // Store each employee's years of service
        double[] bonuses = new double[employeeCount]; // Store each employee's calculated bonus
        double[] newSalaries = new double[employeeCount]; // Store each employee's updated salary

        double totalBonus = 0.0; // Accumulate the total bonus Zara has to pay
        double totalOldSalary = 0.0; // Accumulate the sum of all old salaries
        double totalNewSalary = 0.0; // Accumulate the sum of all new salaries

        for (int i = 0; i < employeeCount; i++) { // Collect valid salary and service years for each employee
            System.out.print("Enter salary for employee " + (i + 1) + ": "); // Prompt for salary
            double salary = scanner.nextDouble(); // Read the salary input

            System.out.print("Enter years of service for employee " + (i + 1) + ": "); // Prompt for years of service
            double years = scanner.nextDouble(); // Read the years of service input

            if (salary <= 0 || years < 0) { // Reject non-positive salaries or negative years of service
                System.out.println("Invalid input. Salary must be positive and years of service cannot be negative. Please enter again."); // Ask for re-entry
                i--; // Decrement index so this employee slot is repeated
                continue; // Skip saving invalid values
            }

            salaries[i] = salary; // Save valid salary in the array
            yearsOfService[i] = years; // Save valid years of service in the array
        }

        for (int i = 0; i < employeeCount; i++) { // Compute bonus, new salary, and company totals
            double bonusRate = (yearsOfService[i] > 5) ? 0.05 : 0.02; // 5% for > 5 years, 2% otherwise (including <= 5 years)
            bonuses[i] = salaries[i] * bonusRate; // Calculate bonus amount
            newSalaries[i] = salaries[i] + bonuses[i]; // Compute new salary after bonus

            totalBonus += bonuses[i]; // Add to total bonus payout
            totalOldSalary += salaries[i]; // Add to total old salary
            totalNewSalary += newSalaries[i]; // Add to total new salary
        }

        System.out.println("\n--- Employee Bonus Summary ---"); // Print section header
        for (int i = 0; i < employeeCount; i++) { // Display each employee's breakdown
            System.out.println("Employee " + (i + 1)
                    + "  Old Salary: " + salaries[i]
                    + " , Years: " + yearsOfService[i]
                    + " , Bonus: " + bonuses[i]
                    + " , New Salary: " + newSalaries[i]); // Print row details
        }

        System.out.println("\nTotal Old Salary: " + totalOldSalary); // Print combined old salary
        System.out.println("Total Bonus Payout: " + totalBonus); // Print combined bonus payout
        System.out.println("Total New Salary: " + totalNewSalary); // Print combined new salary

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
