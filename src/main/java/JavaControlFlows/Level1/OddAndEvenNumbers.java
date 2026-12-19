package JavaControlFlows.Level1;

/*
16. Create a program to print odd and even numbers between 1 to the number entered by the user.

Hint =>
a. Get an integer input from the user, assign to a variable number and check for Natural Number
b. Using a for loop, iterate from 1 to the number
c. In each iteration of the loop, print the number is odd or even number

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class OddAndEvenNumbers {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a natural number: "); // Ask the user for a positive whole number
        int number = scanner.nextInt(); // Store the user's input

        if (number > 0) { // Check that the input is a natural number (1, 2, 3, ...)
            for (int i = 1; i <= number; i++) { // Go through every number from 1 up to 'number'
                if (i % 2 == 0) { // Check if dividing by 2 leaves no remainder
                    System.out.println(i + " is an even number"); // Print that the number is even
                } else { // Otherwise, dividing by 2 leaves a remainder of 1
                    System.out.println(i + " is an odd number"); // Print that the number is odd
                }
            }
        } else { // Run if the user did not enter a natural number
            System.out.println("The number " + number + " is not a natural number."); // Inform the user
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}