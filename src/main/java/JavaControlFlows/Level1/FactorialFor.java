package JavaControlFlows.Level1;

/*
15. Rewrite program 14 using for loop

Hint =>
a. Take the integer input, check for natural number and determine the factorial using for loop and finally print the result.

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class FactorialFor {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a natural number: "); // Ask the user for a positive whole number
        int number = scanner.nextInt(); // Store the user's input

        if (number > 0) { // Check that the input is a natural number (1, 2, 3, ...)
            long factorial = 1; // Keep a running product starting at 1 (long holds large results safely)

            for (int i = 1; i <= number; i++) { // Multiply every whole number from 1 up to 'number'
                factorial *= i; // Update the running product
            }

            System.out.println("Factorial of " + number + " is " + factorial); // Print the final result
        } else { // Run if the number is not a natural number
            System.out.println("The number " + number + " is not a natural number."); // Inform the user
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
