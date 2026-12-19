package JavaControlFlows.Level1;

/*
14. Write a Program to find the factorial of an integer entered by the user.

Hint =>
a. For example, the factorial of 4 is 1 * 2 * 3 * 4 which is 24.
b. Take an integer input from the user and assign it to the variable. Check the user has entered a positive integer.
c. Using a while loop, compute the factorial.
d. Print the factorial at the end.

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class FactorialWhile {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a positive integer: "); // Ask the user for a whole number
        int number = scanner.nextInt(); // Store the user's input

        if (number > 0) { // Check that the user entered a positive integer
            long factorial = 1; // Keep a running product starting at 1 (long holds large results safely)
            int counter = 1; // Start multiplying from 1

            while (counter <= number) { // Keep multiplying until counter reaches the user's number
                factorial *= counter; // Multiply the running product by counter
                counter++; // Move to the next number
            }

            System.out.println("Factorial of " + number + " is " + factorial); // Print the final result
        } else { // Run if the number is 0 or negative
            System.out.println("Please enter a positive integer."); // Tell the user what input is expected
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
