package JavaControlFlows.Level2;

/*
12. Create a program to find all the multiple of a number taken as user input below 100.

Hint =>
a. Get input value for a variable named number.
b. Run a for loop backward: from i = 100 to i = 1.
c. Inside the loop, check if i perfectly divide the number.
d. If true, print the number and continue the loop.

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class MultiplesBelowHundred {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a positive integer: "); // Ask the user for a whole number
        int number = scanner.nextInt(); // Save the input number

        System.out.println("Multiples of " + number + " below 100:"); // Print a heading for the output

        for (int i = 100; i >= 1; i--) { // Count backwards from 100 down to 1
            if (i % number == 0) { // Check if i is a multiple of the user's number (i.e., number divides i evenly)
                System.out.println(i); // Print the matching multiple
                continue; // Move straight to the next iteration of the loop
            }
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}