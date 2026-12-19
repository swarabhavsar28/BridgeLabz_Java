package JavaControlFlows.Level1;

/*
13. Rewrite the program number 12 with the for loop instead of a while loop to find the sum of n Natural Numbers.

Hint =>
a. Take the user input number and check whether it's a Natural number
b. If it's a natural number Compute using formulae as well as compute using for loop
c. Compare the two results and print the result

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class CompareNaturalSumFor {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a number: "); // Ask the user for a number
        int n = scanner.nextInt(); // Store the whole number entered by the user

        if (n > 0) { // Check whether n is a natural number (positive counting number: 1, 2, 3, ...)
            int formulaSum = n * (n + 1) / 2; // Compute the sum using the shortcut math formula

            int loopSum = 0; // Store the sum calculated step by step
            for (int i = 1; i <= n; i++) { // Count from 1 up to n one number at a time
                loopSum += i; // Add the current number to loopSum
            }

            System.out.println("Sum using formula: " + formulaSum); // Show the formula result
            System.out.println("Sum using for loop: " + loopSum); // Show the loop result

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