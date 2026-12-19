package JavaControlFlows.Level1;

/*
6. Write a program to check whether a number is positive, negative, or zero.

Hint =>
a. Get integer input from the user and store it in the number variable.
b. If the number is positive, print positive.
c. If the number is negative, print negative.
d. If the number is zero, print zero.

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class CheckNumberSign {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a number: "); // Ask the user to type a number
        int number = scanner.nextInt(); // Save the whole number entered by the user

        if (number > 0) { // Check if the number is greater than zero
            System.out.println("positive"); // Print that the number is positive
        } else if (number < 0) { // Check if the number is less than zero
            System.out.println("negative"); // Print that the number is negative
        } else { // Handle the only remaining case, which is zero
            System.out.println("zero"); // Print that the number is zero
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}