package JavaArrays.Level1;

/*
10. FizzBuzz from 0 to a positive integer stored in a String array and printed by position.

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class FizzBuzzArray {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a positive integer: "); // Ask the user for a number
        int number = scanner.nextInt(); // Store the input number

        if (number <= 0) { // Verify that the input is a positive integer
            System.out.println("Please enter a positive integer greater than 0."); // Report invalid input
            scanner.close(); // Close the keyboard reader before exiting
            return; // Stop the program early
        }

        String[] results = new String[number + 1]; // Store FizzBuzz outputs for indices 0 through 'number'

        for (int i = 0; i <= number; i++) { // Compute each entry from 0 to 'number'
            if (i % 3 == 0 && i % 5 == 0) { // Check multiples of both 3 and 5 first
                results[i] = "FizzBuzz"; // Save FizzBuzz
            } else if (i % 3 == 0) { // Check multiples of 3
                results[i] = "Fizz"; // Save Fizz
            } else if (i % 5 == 0) { // Check multiples of 5
                results[i] = "Buzz"; // Save Buzz
            } else { // Handle all other numbers
                results[i] = String.valueOf(i); // Save the number as text
            }
        }

        for (int i = 0; i < results.length; i++) { // Print every stored entry with its index position
            System.out.println("Position " + i + " = " + results[i]); // Display formatted result
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
