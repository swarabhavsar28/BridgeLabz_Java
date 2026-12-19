package JavaControlFlows.Level2;

/*
9. Create a program to print the greatest factor of a number beside itself using a loop.

Hint =>
a. Get an integer input and assign it to the number variable. As well as define a greatestFactor variable and assign it to 1
b. Create a for loop that runs from last but one till 1 as in i = number - 1 to i = 1.
c. Inside the loop, check if the number is perfectly divisible by i then assign i to greatestFactor variable and break the loop.
d. Display the greatestFactor variable outside the loop

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class GreatestFactor {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a number: "); // Ask the user for a whole number
        int number = scanner.nextInt(); // Store the input number

        int greatestFactor = 1; // Default greatest factor (other than the number itself)

        for (int i = number - 1; i >= 1; i--) { // Count backwards from one less than the number down to 1
            if (number % i == 0) { // Check if i divides the number evenly with zero remainder
                greatestFactor = i; // Save the first (largest) factor found
                break; // Stop the loop early since we already have the greatest factor
            }
        }

        System.out.println("Greatest factor of " + number + " besides itself is: " + greatestFactor); // Print the result

        scanner.close(); // Close the keyboard reader to free up memory
    }
}