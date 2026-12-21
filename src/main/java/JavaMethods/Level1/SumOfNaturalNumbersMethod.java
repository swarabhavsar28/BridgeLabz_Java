package JavaMethods.Level1;

/*
7. Write a program to find the sum of n natural numbers using loop
Hint => Get integer input from the user. Write a Method to find the sum of n natural numbers
using loop

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool to read keyboard input

// Main container for the program
public class SumOfNaturalNumbersMethod {
    // Method to compute the sum of 1..n using a loop
    public static int sumNaturalNumbers(int n) {
        int sum = 0; // Accumulate running total
        for (int i = 1; i <= n; i++) { // Add each natural number from 1 to n
            sum += i; // Update sum
        }
        return sum; // Return computed sum
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a natural number (n): "); // Prompt for n
        int n = scanner.nextInt(); // Read n

        if (n <= 0) { // Validate natural number input
            System.out.println("Please enter a natural number greater than 0."); // Report invalid input
            scanner.close(); // Close Scanner before exiting
            return; // Stop early
        }

        int sum = sumNaturalNumbers(n); // Compute sum via helper method
        System.out.println("Sum of first " + n + " natural numbers: " + sum); // Display result

        scanner.close(); // Close Scanner to free memory
    }
}