package JavaControlFlows.Level1;

/*
10. Write a program to find the sum of numbers until the user enters 0

Hint =>
a. Create a variable total of type double initialize to 0.0. Also, create a variable to store the double value the user enters
b. Use the while loop to check if the user entered is 0
c. If the user entered value is not 0 then inside the while block add user entered value to the total and ask the user to input again
d. The loop will continue till the user enters zero and outside the loop display the total value

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class SumUntilZero {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        double total = 0.0; // Keep a running sum starting at 0.0
        System.out.print("Enter a number (0 to stop): "); // Ask for the first number
        double value = scanner.nextDouble(); // Read the first decimal or whole number

        while (value != 0.0) { // Keep looping as long as the user has not entered 0
            total += value; // Add the entered number to the running total
            System.out.print("Enter a number (0 to stop): "); // Ask for the next number
            value = scanner.nextDouble(); // Read the next number
        }

        System.out.println("Total = " + total); // Print the final sum after the loop ends

        scanner.close(); // Close the keyboard reader to free up memory
    }
}