package JavaArrays.Level1;

/*
2. Check sign and parity for 5 numbers in an array, then compare first and last elements.

Hint =>
a. Read 5 integers into an array.
b. Loop through the array; for positive numbers also print even/odd; print negative or zero otherwise.
c. Compare the first and last elements and report greater, less, or equal.

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class FiveNumbersCheck {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        int[] numbers = new int[5]; // Create a fixed list (array) to hold 5 whole numbers

        for (int i = 0; i < numbers.length; i++) { // Repeat 5 times to collect each number
            System.out.print("Enter number " + (i + 1) + ": "); // Prompt the user for the current number
            numbers[i] = scanner.nextInt(); // Save the typed number into the array
        }

        for (int i = 0; i < numbers.length; i++) { // Inspect every number stored in the array
            int current = numbers[i]; // Grab the current value for readability
            if (current > 0) { // Check if the number is positive
                if (current % 2 == 0) { // Check if dividing by 2 leaves no remainder
                    System.out.println(current + " is positive and even."); // Print positive even result
                } else { // Otherwise it is odd
                    System.out.println(current + " is positive and odd."); // Print positive odd result
                }
            } else if (current < 0) { // Check if the number is negative
                System.out.println(current + " is negative."); // Print negative result
            } else { // Handle the zero case
                System.out.println(current + " is zero."); // Print zero result
            }
        }

        int first = numbers[0]; // Read the first element in the array
        int last = numbers[numbers.length - 1]; // Read the last element in the array

        if (first > last) { // Check if the first value is bigger
            System.out.println("First element (" + first + ") is greater than last element (" + last + ")."); // Report greater
        } else if (first < last) { // Check if the first value is smaller
            System.out.println("First element (" + first + ") is less than last element (" + last + ")."); // Report less
        } else { // Otherwise both values match
            System.out.println("First element (" + first + ") is equal to last element (" + last + ")."); // Report equal
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
