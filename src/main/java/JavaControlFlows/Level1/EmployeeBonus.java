package JavaControlFlows.Level1;

/*
17. Create a program to find the bonus of employees based on their years of service.

Hint =>
a. Zara decided to give a bonus of 5% to employees whose year of service is more than 5 years.
b. Take salary and year of service in the year as input.
c. Print the bonus amount.

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class EmployeeBonus {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter salary: "); // Ask the user for the employee's salary
        double salary = scanner.nextDouble(); // Save the salary amount

        System.out.print("Enter years of service: "); // Ask how many years the employee has worked
        int yearsOfService = scanner.nextInt(); // Save the years of service

        double bonus = 0.0; // Start with zero bonus by default

        if (yearsOfService > 5) { // Check if the employee qualifies for the 5% bonus
            bonus = salary * 0.05; // Calculate 5% of the salary
        }

        System.out.println("Bonus amount: " + bonus); // Print the final bonus amount

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
