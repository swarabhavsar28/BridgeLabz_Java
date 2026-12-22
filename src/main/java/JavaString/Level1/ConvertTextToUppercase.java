package JavaString.Level1;

/*
9. Write a program to convert the complete text to uppercase and compare the results.

Hint =>
a. Take user input using the Scanner nextLine() method to take the complete text into a
   String variable.
b. Write a method using charAt() to convert lowercase ASCII letters ('a'-'z') to uppercase
   ('A'-'Z') by subtracting 32.
c. Write a method to compare two strings using charAt() and return a boolean result.
d. In main(), compare the manual uppercase result against the built-in conversion using the
   custom comparison method and display the result.

Explanation =>
Reads a full line of text, converts lowercase letters to uppercase via ASCII offset (-32)
using charAt(), compares the result against String.toUpperCase() with a custom charAt()
comparator, and prints the comparison outcome.

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for manual uppercase conversion and charAt() comparison
public class ConvertTextToUppercase {
    // Convert lowercase characters ('a'..'z') to uppercase ('A'..'Z') using charAt() and ASCII - 32
    public static String toUpperCaseManual(String text) {
        StringBuilder result = new StringBuilder(text.length()); // Buffer for converted text
        for (int i = 0; i < text.length(); i++) { // Scan every character
            char ch = text.charAt(i); // Read current character
            if (ch >= 'a' && ch <= 'z') { // Lowercase ASCII range (97..122)
                result.append((char) (ch - 32)); // Shift to uppercase ASCII (65..90)
            } else { // Non-lowercase characters stay unchanged
                result.append(ch); // Append as-is
            }
        }
        return result.toString(); // Return uppercase string
    }

    // Compare two strings character-by-character using charAt()
    public static boolean compareUsingCharAt(String first, String second) {
        if (first.length() != second.length()) { // Length mismatch means not equal
            return false; // Return false early
        }
        for (int i = 0; i < first.length(); i++) { // Compare every index
            if (first.charAt(i) != second.charAt(i)) { // Character mismatch
                return false; // Return false early
            }
        }
        return true; // Strings are identical
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter complete text: "); // Prompt for full line
        String text = scanner.nextLine(); // Read complete text

        String manualUpper = toUpperCaseManual(text); // Custom uppercase conversion
        String builtInUpper = text.toUpperCase(); // Built-in uppercase conversion
        boolean areEqual = compareUsingCharAt(manualUpper, builtInUpper); // Compare results

        System.out.println("Manual uppercase : " + manualUpper); // Display manual result
        System.out.println("toUpperCase()    : " + builtInUpper); // Display built-in result
        System.out.println("Results match    : " + areEqual); // Display match status

        scanner.close(); // Close Scanner to free memory
    }
}