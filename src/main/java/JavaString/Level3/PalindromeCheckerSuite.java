package JavaString.Level3;

/*
7. Write a program to check if a text is palindrome and display the result.

Hint =>
1. Logic 1 (Iterative): Compare characters from start and end moving inward; return false on mismatch.
2. Logic 2 (Recursive): Base case start >= end returns true; compare start/end chars and recurse.
3. Logic 3 (Character Array): Reverse the string using charAt() into a char array, compare it
   with text.toCharArray().
4. In main(), run all three palindrome checks and display the results.

Explanation =>
Reads a line of text and verifies whether it reads the same forward and backward using three
independent static methods (two-pointer loop, recursion, and reversed char-array comparison),
printing all three boolean results.

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for checking palindromes via iterative, recursive, and array-reversal logic
public class PalindromeCheckerSuite {
    // Logic 1: Iterative two-pointer palindrome check
    public static boolean isPalindromeIterative(String text) {
        int start = 0; // Start index
        int end = text.length() - 1; // End index

        while (start < end) { // Move pointers inward
            if (text.charAt(start) != text.charAt(end)) { // Mismatch found
                return false; // Not a palindrome
            }
            start++; // Advance start
            end--; // Retreat end
        }
        return true; // All mirrored pairs matched
    }

    // Logic 2: Recursive palindrome check
    public static boolean isPalindromeRecursive(String text, int start, int end) {
        if (start >= end) { // Base case: pointers met or crossed
            return true; // Palindrome confirmed
        }
        if (text.charAt(start) != text.charAt(end)) { // Mismatch found
            return false; // Not a palindrome
        }
        return isPalindromeRecursive(text, start + 1, end - 1); // Recurse inward
    }

    // Helper for Logic 3: Reverse a string using charAt() and return as char[]
    public static char[] reverseToCharArray(String text) {
        char[] reversed = new char[text.length()]; // Allocate reversed array
        for (int i = 0; i < text.length(); i++) { // Fill from end to start
            reversed[i] = text.charAt(text.length() - 1 - i); // Mirror index
        }
        return reversed; // Return reversed char array
    }

    // Logic 3: Compare original char[] with reversed char[]
    public static boolean isPalindromeCharArray(String text) {
        char[] original = text.toCharArray(); // Original character array
        char[] reversed = reverseToCharArray(text); // Reversed character array

        for (int i = 0; i < original.length; i++) { // Compare every index
            if (original[i] != reversed[i]) { // Mismatch found
                return false; // Not a palindrome
            }
        }
        return true; // Arrays are identical
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter text to check palindrome: "); // Prompt for input
        String text = scanner.nextLine(); // Read complete text

        boolean iterativeResult = isPalindromeIterative(text); // Logic 1
        boolean recursiveResult = isPalindromeRecursive(text, 0, text.length() - 1); // Logic 2
        boolean arrayResult = isPalindromeCharArray(text); // Logic 3

        System.out.println("Logic 1 (Iterative) : " + iterativeResult); // Display iterative result
        System.out.println("Logic 2 (Recursive) : " + recursiveResult); // Display recursive result
        System.out.println("Logic 3 (CharArray) : " + arrayResult); // Display array result

        scanner.close(); // Close Scanner to free memory
    }
}