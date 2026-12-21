package JavaMethods.Level2;

/*
2. Write a program to find the sum of n natural numbers using recursive method and compare
the result with the formulae n*(n+1)/2 and show the result from both computations is correct.

Hint =>
a. Take the user input number and check whether it's a Natural number, if not exit
b. Write a Method to find the sum of n natural numbers using recursion
c. Write a Method to find the sum of n natural numbers using the formulae n*(n+1)/2
d. Compare the two results and print the result

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class RecursiveVsFormulaNaturalSum {
    // Recursive method to compute sum of natural numbers 1..n
    public static int sumRecursive(int n) {
        if (n == 1) { // Base case
            return 1; // Sum of first 1 natural number is 1
        }
        return n + sumRecursive(n - 1); // Recursive step
    }

    // Formula method to compute sum of natural numbers using n*(n+1)/2
    public static int sumFormula(int n) {
        return (n * (n + 1)) / 2; // Closed-form arithmetic series formula
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a natural number (n): "); // Prompt for n
        int n = scanner.nextInt(); // Read n

        if (n <= 0) { // Check whether n is a natural number
            System.out.println("Not a natural number. Exiting program."); // Report invalid input
            scanner.close(); // Close Scanner before exiting
            return; // Exit early
        }

        int recursiveSum = sumRecursive(n); // Compute sum recursively
        int formulaSum = sumFormula(n); // Compute sum via formula

        System.out.println("Recursive sum: " + recursiveSum); // Print recursive result
        System.out.println("Formula sum (n*(n+1)/2): " + formulaSum); // Print formula result

        if (recursiveSum == formulaSum) { // Verify both computations match
            System.out.println("Comparison: Both computations match and are correct."); // Confirm equality
        } else { // Mismatch fallback
            System.out.println("Comparison: Results do not match."); // Report mismatch
        }

        scanner.close(); // Close Scanner to free memory
    }
}
