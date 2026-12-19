package JavaControlFlows.Level1;

/*
12. Write a program to find the sum of n natural numbers using while loop compare the result with the formulae n*(n+1)/2 and show the result from both computations was correct.

Hint =>
a. Take the user input number and check whether it's a Natural number
b. If it's a natural number Compute using formulae as well as compute using while loop
c. Compare the two results and print the result

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class CompareNaturalSum {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a number: "); // Ask the user for a number
        int n = scanner.nextInt(); // Store the whole number entered by the user

        if (n > 0) { // Check whether n is a natural number (positive counting number: 1, 2, 3, ...)
            int formulaSum = n * (n + 1) / 2; // Compute the sum using the shortcut math formula

            int loopSum = 0; // Store the sum calculated step by step
            int counter = 1; // Start counting from 1
            while (counter <= n) { // Keep adding until the counter passes n
                loopSum += counter; // Add the current number to loopSum
                counter++; // Move to the next number
            }

            System.out.println("Sum using formula: " + formulaSum); // Show the formula result
            System.out.println("Sum using while loop: " + loopSum); // Show the loop result

            if (formulaSum == loopSum) { // Verify that both methods produced the exact same answer
                System.out.println("Both computations match and are correct."); // Confirm match
            } else { // Handle the unlikely mismatch case
                System.out.println("The two computations do not match."); // Report mismatch
            }
        } else { // Run if the user did not enter a positive natural number
            System.out.println("The number " + n + " is not a natural number."); // Inform the user
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}