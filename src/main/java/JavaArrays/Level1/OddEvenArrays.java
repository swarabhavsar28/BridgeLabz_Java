package JavaArrays.Level1;

/*
7. Separate odd and even numbers from 1 to n into two arrays and print both.

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class OddEvenArrays {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a natural number: "); // Ask for a positive whole number
        int number = scanner.nextInt(); // Store the input number

        if (number <= 0) { // Verify that the number is a natural number (1, 2, 3, ...)
            System.out.println("Error: Please enter a natural number greater than 0."); // Report invalid input
            scanner.close(); // Close the keyboard reader before exiting
            return; // Exit the program early
        }

        int size = number / 2 + 1; // Compute a safe array capacity as specified
        int[] evenNumbers = new int[size]; // Array to hold even numbers
        int[] oddNumbers = new int[size]; // Array to hold odd numbers

        int evenIndex = 0; // Track the next open slot in evenNumbers
        int oddIndex = 0; // Track the next open slot in oddNumbers

        for (int i = 1; i <= number; i++) { // Check every number from 1 up to 'number'
            if (i % 2 == 0) { // Check if the number is even
                evenNumbers[evenIndex] = i; // Save into the even array
                evenIndex++; // Advance the even array index
            } else { // Otherwise the number is odd
                oddNumbers[oddIndex] = i; // Save into the odd array
                oddIndex++; // Advance the odd array index
            }
        }

        System.out.print("Even numbers: "); // Label the even output
        for (int i = 0; i < evenIndex; i++) { // Print only the populated even slots
            System.out.print(evenNumbers[i] + (i < evenIndex - 1 ? ", " : "")); // Separate values with commas
        }
        System.out.println(); // Move to a new line

        System.out.print("Odd numbers: "); // Label the odd output
        for (int i = 0; i < oddIndex; i++) { // Print only the populated odd slots
            System.out.print(oddNumbers[i] + (i < oddIndex - 1 ? ", " : "")); // Separate values with commas
        }
        System.out.println(); // Move to a new line

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
