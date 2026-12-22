package JavaString.Level1;

/*
10. Write a program to convert the complete text to lowercase and compare the results.

Hint =>
1. Take user input using the Scanner nextLine() method to take the complete text into a String variable.
2. Write a method using charAt() to convert uppercase ASCII letters ('A'-'Z') to lowercase
   ('a'-'z') by adding 32 (ASCII difference between 'a'/97 and 'A'/65).
3. Write a method to compare two strings using the charAt() method and return a boolean result.
4. In main(), use String.toLowerCase() to get the reference lowercase text, compare it with the
   user-defined conversion using the charAt() comparison method, and display the result.

Explanation =>
Reads a full line of text, converts uppercase characters to lowercase via ASCII + 32 using charAt(),
compares the manual result against String.toLowerCase() with a custom charAt() comparator, and
prints both outputs along with the match status.

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for manual lowercase conversion and charAt() comparison
public class ConvertTextToLowercase {
    // Convert uppercase characters ('A'..'Z') to lowercase ('a'..'z') using charAt() and ASCII + 32
    public static String toLowerCaseManual(String text) {
        StringBuilder result = new StringBuilder(text.length()); // Buffer for converted text
        for (int i = 0; i < text.length(); i++) { // Scan every character
            char ch = text.charAt(i); // Read current character
            if (ch >= 'A' && ch <= 'Z') { // Uppercase ASCII range (65..90)
                result.append((char) (ch + 32)); // Shift to lowercase ASCII (97..122)
            } else { // Non-uppercase characters stay unchanged
                result.append(ch); // Append as-is
            }
        }
        return result.toString(); // Return lowercase string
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

        String manualLower = toLowerCaseManual(text); // Custom lowercase conversion
        String builtInLower = text.toLowerCase(); // Built-in lowercase conversion
        boolean areEqual = compareUsingCharAt(manualLower, builtInLower); // Compare results

        System.out.println("Manual lowercase : " + manualLower); // Display manual result
        System.out.println("toLowerCase()    : " + builtInLower); // Display built-in result
        System.out.println("Results match    : " + areEqual); // Display match status

        scanner.close(); // Close Scanner to free memory
    }
}