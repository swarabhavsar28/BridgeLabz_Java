package JavaControlFlows.Level1;

/*
11. Rewrite the program 10 to find the sum until the user enters 0 or a negative number using while loop and break statement

Hint =>
a. Use infinite while loop as in while (true)
b. Take the user entry and check if the user entered 0 or a negative number to break the loop using break;

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class SumUntilZeroOrNegative {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        double total = 0.0; // Keep a running total starting at 0.0

        while (true) { // Repeat forever until the program hits a break statement
            System.out.print("Enter a positive number (0 or negative to stop): "); // Prompt the user for input
            double value = scanner.nextDouble(); // Read the number entered by the user

            if (value <= 0) { // Stop if the user enters 0 or a negative number
                break; // Exit the loop immediately
            }

            total += value; // Add the positive number to the running total
        }

        System.out.println("Total = " + total); // Print the final sum

        scanner.close(); // Close the keyboard reader to free up memory
    }
}