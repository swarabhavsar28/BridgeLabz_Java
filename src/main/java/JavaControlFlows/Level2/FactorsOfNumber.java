package JavaControlFlows.Level2;

/*
11. Create a program to find the factors of a number taken as user input.

Hint =>
a. Get the input value for a variable named number.
b. Run a for loop from i = 1 to i < number.
c. In each iteration of the loop, check if number is perfectly divisible by i.
d. If true, print the value of i.

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class FactorsOfNumber {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a positive integer: "); // Ask the user for a whole number
        int number = scanner.nextInt(); // Save the input number

        System.out.println("Factors of " + number + " (below itself):"); // Print a heading for the output

        for (int i = 1; i < number; i++) { // Test every number from 1 up to one less than the input
            if (number % i == 0) { // Check if i divides the number evenly with no remainder
                System.out.println(i); // Print i because it is a factor
            }
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}