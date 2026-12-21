package JavaMethods.Level3;

/*
4. Extend or Create a NumberChecker utility class with static methods for:
   a. Digit count and digit array extraction
   b. Reverse the digits array
   c. Compare two arrays and check if they are equal
   d. Check if a number is a palindrome using the digits array
   e. Check if a number is a duck number using the digits array

* Author: Swara Bhavsar
* Date: 21-12-2026
*/

import java.util.Arrays; // Bring in Arrays utility for clean output
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Utility class containing static digit-reversal, comparison, and palindrome helpers
class NumberCheckerPalindrome {
    // Count the number of digits in a number
    public static int countDigits(long number) {
        long n = Math.abs(number); // Use magnitude
        if (n == 0) { // Zero has 1 digit
            return 1; // Return 1
        }
        int count = 0; // Digit counter
        while (n != 0) { // Loop while digits remain
            n /= 10; // Drop last digit
            count++; // Increment counter
        }
        return count; // Return digit count
    }

    // Store digits of a number in an array (most-significant to least-significant)
    public static int[] toDigitsArray(long number) {
        long n = Math.abs(number); // Use magnitude
        int count = countDigits(n); // Determine array size
        int[] digits = new int[count]; // Allocate digits array
        for (int i = count - 1; i >= 0; i--) { // Fill from end to start
            digits[i] = (int) (n % 10); // Extract last digit
            n /= 10; // Remove last digit
        }
        return digits; // Return digits array
    }

    // Return a new array containing the reversed elements of digits
    public static int[] reverseArray(int[] digits) {
        int[] reversed = new int[digits.length]; // Allocate reversed array
        for (int i = 0; i < digits.length; i++) { // Copy from end to start
            reversed[i] = digits[digits.length - 1 - i]; // Assign reversed element
        }
        return reversed; // Return reversed array
    }

    // Compare two integer arrays for element-by-element equality
    public static boolean areArraysEqual(int[] first, int[] second) {
        if (first == null || second == null) { // Guard against null arrays
            return first == second; // True only if both null
        }
        if (first.length != second.length) { // Length mismatch
            return false; // Arrays cannot be equal
        }
        for (int i = 0; i < first.length; i++) { // Compare each element
            if (first[i] != second[i]) { // Mismatch found
                return false; // Return false early
            }
        }
        return true; // All elements match
    }

    // Check whether a number is a palindrome using its digits array
    public static boolean isPalindrome(long number) {
        if (number < 0) { // Negative signs prevent numeric palindrome match
            return false; // Return false
        }
        int[] digits = toDigitsArray(number); // Extract digits array
        int[] reversed = reverseArray(digits); // Reverse digits array
        return areArraysEqual(digits, reversed); // Compare original and reversed arrays
    }

    // Check whether the digits array contains a non-zero digit
    public static boolean isDuckNumber(int[] digits) {
        for (int d : digits) { // Inspect each digit
            if (d != 0) { // Non-zero digit found
                return true; // Valid duck number per prompt rule
            }
        }
        return false; // All digits are zero
    }
}

// Main container demonstrating NumberCheckerPalindrome static methods
public class NumberCheckerPalindromeDemo {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter an integer: "); // Prompt for input number
        long number = scanner.nextLong(); // Read number

        int count = NumberCheckerPalindrome.countDigits(number); // Count digits
        int[] digits = NumberCheckerPalindrome.toDigitsArray(number); // Extract digits array
        int[] reversed = NumberCheckerPalindrome.reverseArray(digits); // Reverse digits array
        boolean equal = NumberCheckerPalindrome.areArraysEqual(digits, reversed); // Compare arrays
        boolean palindrome = NumberCheckerPalindrome.isPalindrome(number); // Check palindrome
        boolean duck = NumberCheckerPalindrome.isDuckNumber(digits); // Check duck number

        System.out.println("Digit count: " + count); // Display count
        System.out.println("Digits array: " + Arrays.toString(digits)); // Display digits
        System.out.println("Reversed digits: " + Arrays.toString(reversed)); // Display reversed digits
        System.out.println("Original equals reversed: " + equal); // Display array equality
        System.out.println("Is Palindrome number: " + palindrome); // Display palindrome status
        System.out.println("Is Duck number: " + duck); // Display duck status

        scanner.close(); // Close Scanner to free memory
    }
}
