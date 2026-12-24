package objectOrientedProgrammingFundamentals.JavaClassAndObject.Level2;

/*
Level 2 - 3. Program to Check Palindrome String
Create a PalindromeChecker class with an attribute text. Add methods to check if the text is a
palindrome and display the result.

Hint =>
Compare characters from both ends moving inward; handle null/empty text safely.

Explanation =>
Encapsulates text inside PalindromeChecker and verifies symmetry with a two-pointer scan.

* Author: Swara Bhavsar
* Date: 24-12-2026
*/
// Main container for PalindromeChecker demonstration
public class PalindromeCheckerDemo {
    // Encapsulated PalindromeChecker model
    static class PalindromeChecker {
        private String text; // Input text to verify

        public PalindromeChecker(String text) {
            this.text = text; // Assign text
        }

        public String getText() { return text; } // Read text
        public void setText(String text) { this.text = text; } // Update text

        public boolean isPalindrome() {
            if (text == null) { // Null guard
                return false; // Treat null as non-palindrome
            }
            int left = 0; // Start pointer
            int right = text.length() - 1; // End pointer
            while (left < right) { // Compare mirrored positions
                if (text.charAt(left) != text.charAt(right)) { // Mismatch found
                    return false; // Not a palindrome
                }
                left++; // Advance left
                right--; // Retreat right
            }
            return true; // Symmetric string
        }

        public void displayResult() {
            System.out.println("\"" + text + "\" is palindrome: " + isPalindrome()); // Print result
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        PalindromeChecker checker = new PalindromeChecker("madam"); // Create checker
        checker.displayResult(); // Display result
    }
}
