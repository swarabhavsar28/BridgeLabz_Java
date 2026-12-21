package JavaArrays.Level1;

/*
3. Store and print the multiplication table (1 to 10) of a user-entered integer using an array.

Hint =>
a. Read 'number' and create an array for 10 results.
b. Loop 1 to 10 to fill the array.
c. Print each entry as "number * i = result".

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class MultiplicationTableArray {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a number: "); // Ask the user for a whole number
        int number = scanner.nextInt(); // Store the user's input

        int[] table = new int[10]; // Allocate space for products from 1*number up to 10*number

        for (int i = 1; i <= 10; i++) { // Compute multipliers 1 through 10
            table[i - 1] = number * i; // Save the product at zero-based index i - 1
        }

        for (int i = 1; i <= 10; i++) { // Display every saved product in order
            System.out.println(number + " * " + i + " = " + table[i - 1]); // Print the formatted line
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}