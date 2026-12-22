package JavaString.Level2;

/*
7. Write a program to trim the leading and trailing spaces from a string using the charAt()
method.

Hint =>
a. Create a method to find the start and end indexes after trimming leading and trailing
   spaces using charAt(), returning int[]{start, end}.
b. Create a method to extract a substring using charAt() with (String, start, end).
c. Create a method to compare two strings using charAt() and return a boolean.
d. In main(), trim using the custom methods, compare against String.trim(), and display the result.

Explanation =>
Reads a line of text, scans from both ends with charAt() to locate the non-space [start, end)
bounds, slices the trimmed text manually, compares it with String.trim() using a charAt()
comparator, and prints both results.

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for manual string trimming and comparison against String.trim()
public class TrimSpacesCharAt {
    // Find [start, end) bounds after removing leading and trailing spaces
    public static int[] findTrimBounds(String text) {
        int start = 0; // Left boundary index
        int end = text.length(); // Right boundary index (exclusive)

        while (start < end && text.charAt(start) == ' ') { // Skip leading spaces
            start++; // Advance start
        }
        while (end > start && text.charAt(end - 1) == ' ') { // Skip trailing spaces
            end--; // Retreat end
        }
        return new int[]{start, end}; // Return trim bounds
    }

    // Extract a substring [start, end) using charAt()
    public static String substringUsingCharAt(String text, int start, int end) {
        StringBuilder sb = new StringBuilder(Math.max(0, end - start)); // Pre-size buffer
        for (int i = start; i < end; i++) { // Copy characters in bounds
            sb.append(text.charAt(i)); // Append character
        }
        return sb.toString(); // Return sliced string
    }

    // Compare two strings character-by-character using charAt()
    public static boolean compareUsingCharAt(String first, String second) {
        if (first.length() != second.length()) { // Length mismatch
            return false; // Return false early
        }
        for (int i = 0; i < first.length(); i++) { // Compare every character
            if (first.charAt(i) != second.charAt(i)) { // Mismatch found
                return false; // Return false early
            }
        }
        return true; // Strings are identical
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter text with spaces: "); // Prompt for input
        String text = scanner.nextLine(); // Read full line including spaces

        int[] bounds = findTrimBounds(text); // Compute start and end indexes
        String manualTrimmed = substringUsingCharAt(text, bounds[0], bounds[1]); // Custom trim
        String builtInTrimmed = text.trim(); // Built-in trim()
        boolean resultsMatch = compareUsingCharAt(manualTrimmed, builtInTrimmed); // Compare results

        System.out.println("Manual trimmed : \"" + manualTrimmed + "\""); // Display manual output
        System.out.println("String.trim()  : \"" + builtInTrimmed + "\""); // Display built-in output
        System.out.println("Results match  : " + resultsMatch); // Display match status

        scanner.close(); // Close Scanner to free memory
    }
}