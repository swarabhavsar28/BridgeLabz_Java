package JavaString.Level1;

/*
1. Write a program to compare two strings using the charAt() method and check the result
with the built-in String equals() method.

Hint =>
a. Take user input using the Scanner next() method for 2 String variables.
b. Write a method to compare two strings using the charAt() method and return a boolean result.
c. Use the String built-in equals() method to check if the results are the same and display the result.

Explanation =>
Reads two tokens via Scanner.next(), compares lengths and each character with charAt() in a
static helper, verifies agreement with String.equals(), and prints both outcomes.

* Author: Swara Bhavsar
* Date: 21-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for custom charAt() string comparison
public class CompareStringsCharAt {
    // Compare two strings character-by-character using charAt()
    public static boolean compareUsingCharAt(String first, String second) {
        if (first.length() != second.length()) { // Length mismatch means not equal
            return false; // Return false early
        }
        for (int i = 0; i < first.length(); i++) { // Check every character index
            if (first.charAt(i) != second.charAt(i)) { // Mismatch found
                return false; // Return false early
            }
        }
        return true; // All characters match
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter first string: "); // Prompt first word
        String first = scanner.next(); // Read first string

        System.out.print("Enter second string: "); // Prompt second word
        String second = scanner.next(); // Read second string

        boolean charAtResult = compareUsingCharAt(first, second); // Custom comparison
        boolean equalsResult = first.equals(second); // Built-in comparison
        boolean resultsMatch = (charAtResult == equalsResult); // Check agreement

        System.out.println("charAt() comparison result: " + charAtResult); // Display custom result
        System.out.println("equals() comparison result: " + equalsResult); // Display built-in result
        System.out.println("Both methods agree: " + resultsMatch); // Display match status

        scanner.close(); // Close Scanner to free memory
    }
}