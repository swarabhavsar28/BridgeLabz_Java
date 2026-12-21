package JavaArrays.Level2;

/*
5. Take a number as input, store its digits in an array, copy them into a reversed array, and display the reversed order.

Hint =>
a. Read user input for the number.
b. Count the number of digits in the number.
c. Store the digits in an array.
d. Create a second array to hold the digits in reverse order.
e. Display the elements of the reversed array.

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class ReverseNumberUsingArray {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a number: "); // Ask the user for a whole number
        long input = scanner.nextLong(); // Read the input number
        boolean isNegative = input < 0; // Remember if the original number was negative
        long working = Math.abs(input); // Use the positive magnitude for digit extraction

        int count = 0; // Store total digit count
        long temp = working; // Copy working number so we can count digits without losing it
        if (temp == 0) { // Handle 0 as having 1 digit
            count = 1; // Set digit count to 1
        } else { // Count digits for non-zero numbers
            while (temp != 0) { // Loop until no digits remain
                temp /= 10; // Drop the last digit
                count++; // Increment digit counter
            }
        }

        int[] digits = new int[count]; // Store digits extracted from right to left
        temp = working; // Reset copy for extraction
        for (int i = 0; i < count; i++) { // Extract each digit into the array
            digits[i] = (int) (temp % 10); // Store the last digit
            temp /= 10; // Remove the last digit
        }

        int[] reversedDigits = new int[count]; // Store the digits in reverse order of the 'digits' array
        for (int i = 0; i < count; i++) { // Copy from the end of 'digits' to the start of 'reversedDigits'
            reversedDigits[i] = digits[count - 1 - i]; // Place reversed element
        }

        System.out.print("Reversed digits: "); // Print output label
        if (isNegative) { // Restore negative sign if the input was negative
            System.out.print("-"); // Print minus sign
        }
        for (int i = 0; i < reversedDigits.length; i++) { // Display every element of the reversed array
            System.out.print(reversedDigits[i]); // Print digit
        }
        System.out.println(); // End the line

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
