package JavaArrays.Level2;

/*
10. Create a program to take a number as input find the frequency of each digit in the number using an array and display the frequency of each digit
Hint =>
1. Take the input for a number
2. Find the count of digits in the number
3. Find the digits in the number and save them in an array
4. Find the frequency of each digit in the number. For this define a frequency array of size 10, Loop through the digits array, and increase the frequency of each digit
5. Display the frequency of each digit in the number

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class DigitFrequencyArray {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter an integer: "); // Ask the user for a whole number
        long input = scanner.nextLong(); // Read as long to support larger numbers cleanly
        long working = Math.abs(input); // Ignore a minus sign so we count digits of the magnitude

        int count = 0; // Store the total number of digits
        long temp = working; // Copy working value so we can count digits without losing it
        if (temp == 0) { // Handle 0 as having 1 digit
            count = 1; // Set count to 1
        } else { // Count digits for non-zero numbers
            while (temp != 0) { // Loop while digits remain
                temp /= 10; // Remove the last digit
                count++; // Increment digit counter
            }
        }

        int[] digits = new int[count]; // Array to store each digit of the number
        temp = working; // Reset copy for digit extraction
        for (int i = 0; i < count; i++) { // Extract every digit into the digits array
            digits[i] = (int) (temp % 10); // Store the last digit
            temp /= 10; // Remove the last digit
        }

        int[] frequency = new int[10]; // Frequency array for digits 0 through 9
        for (int i = 0; i < digits.length; i++) { // Loop through all stored digits
            frequency[digits[i]]++; // Increment the count for the current digit
        }

        System.out.println("\nDigit frequencies for " + input + ":"); // Print summary heading
        for (int d = 0; d < frequency.length; d++) { // Display the frequency of each digit 0-9
            System.out.println("Digit " + d + ": " + frequency[d]); // Print digit count
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
