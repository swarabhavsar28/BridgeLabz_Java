package JavaArrays.Level2;

/*
4. Rework the digit largest/second-largest program to expand the array by 10 (using a temp array) when index reaches maxDigit so all digits are considered.

Hint =>
a. If index == maxDigit, increase maxDigit by 10 and resize digits array.
b. Copy existing elements into temp of size maxDigit, then assign digits = temp.
c. Find and display the largest and second-largest digits.

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class LargestAndSecondLargestDigitDynamic {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a number: "); // Ask the user for a whole number
        long number = Math.abs(scanner.nextLong()); // Read as long so numbers with more than 10 digits can also be tested

        int maxDigit = 10; // Initial capacity of the digits array
        int[] digits = new int[maxDigit]; // Array to store all extracted digits
        int index = 0; // Track how many digits have been stored

        while (number != 0) { // Repeat until all digits have been extracted
            if (index == maxDigit) { // Expand capacity before storing another digit if full
                maxDigit += 10; // Increase maxDigit by 10 as requested
                int[] temp = new int[maxDigit]; // Create a larger temporary array
                for (int i = 0; i < digits.length; i++) { // Copy all existing digits into temp
                    temp[i] = digits[i]; // Transfer each digit
                }
                digits = temp; // Point digits to the newly resized array
            }

            digits[index] = (int) (number % 10); // Extract the last digit and save it in the array
            number = number / 10; // Remove the last digit from the number
            index++; // Advance the index for the next digit
        }

        int largest = 0; // Track the largest digit found
        int secondLargest = 0; // Track the second largest digit found

        for (int i = 0; i < index; i++) { // Inspect every stored digit
            int current = digits[i]; // Grab the current digit
            if (current > largest) { // Check if this digit beats the current largest
                secondLargest = largest; // Demote the previous largest to second largest
                largest = current; // Update largest
            } else if (current > secondLargest && current != largest) { // Check if it is the next distinct highest digit
                secondLargest = current; // Update second largest
            }
        }

        System.out.println("Largest digit: " + largest); // Print the largest digit
        System.out.println("Second largest digit: " + secondLargest); // Print the second largest digit

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
