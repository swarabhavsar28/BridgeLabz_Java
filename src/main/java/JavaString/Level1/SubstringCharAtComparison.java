package JavaString.Level1;

/*
2. Write a program to create a substring from a String using the charAt() method. Also, use
the String built-in method substring() to find the substring of the text. Finally compare the
two strings and display the results.

Hint =>
a. Take user input using the Scanner next() method for the String, start index, and end index.
b. Write a method to create a substring using charAt() with (String, start, end) parameters.
c. Write a method to compare two strings using charAt() and return a boolean result.
d. Use String.substring() to get the substring, compare both strings, and display the result.

Explanation =>
Validates index bounds [0, start <= end <= length], builds the substring manually with charAt(),
extracts the reference slice with String.substring(), compares both with a charAt() comparator,
and prints the results.

* Author: Swara Bhavsar
* Date: 21-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for substring extraction and comparison
public class SubstringCharAtComparison {
    // Build a substring from start (inclusive) to end (exclusive) using charAt()
    public static String substringUsingCharAt(String text, int start, int end) {
        StringBuilder sb = new StringBuilder(end - start); // Pre-size buffer for slice
        for (int i = start; i < end; i++) { // Copy characters in [start, end)
            sb.append(text.charAt(i)); // Append character at index i
        }
        return sb.toString(); // Return constructed substring
    }

    // Compare two strings character-by-character using charAt()
    public static boolean compareUsingCharAt(String first, String second) {
        if (first.length() != second.length()) { // Different lengths cannot match
            return false; // Return false early
        }
        for (int i = 0; i < first.length(); i++) { // Compare index by index
            if (first.charAt(i) != second.charAt(i)) { // Character mismatch
                return false; // Return false early
            }
        }
        return true; // Strings are identical
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter text: "); // Prompt for text
        String text = scanner.next(); // Read text token

        System.out.print("Enter start index: "); // Prompt start index
        int start = scanner.nextInt(); // Read start index

        System.out.print("Enter end index: "); // Prompt end index
        int end = scanner.nextInt(); // Read end index

        if (start < 0 || end > text.length() || start > end) { // Guard invalid indices
            System.out.println("Invalid indices. Must satisfy 0 <= start <= end <= " + text.length()); // Report error
            scanner.close(); // Close Scanner before exiting
            return; // Stop early
        }

        String customSub = substringUsingCharAt(text, start, end); // Manual substring
        String builtInSub = text.substring(start, end); // Built-in substring
        boolean areEqual = compareUsingCharAt(customSub, builtInSub); // Compare outputs

        System.out.println("charAt() substring: " + customSub); // Display custom result
        System.out.println("substring() result: " + builtInSub); // Display built-in result
        System.out.println("Substrings match: " + areEqual); // Display match status

        scanner.close(); // Close Scanner to free memory
    }
}
