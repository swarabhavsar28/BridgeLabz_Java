package JavaString.Level2;

/*
2. Write a program to split the text into words, compare the result with the split() method
and display the result.

Hint =>
a. Take user input using the Scanner nextLine() method.
b. Create a method to find the length of the String without using the built-in length() method.
c. Create a method to split the text into words using charAt() without split(), recording
   space indexes and extracting words into an array.
d. Create a method to compare two String arrays and return a boolean.
e. In main(), call both splitting methods, compare the arrays, and display the result.

Explanation =>
Reads a full line of text, measures length via charAt() exception-looping, records word
boundaries/space indexes to slice words manually, compares against text.split(" "), and
prints both arrays with the match status.

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Arrays; // Bring in Arrays utility for clean printing
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for manual word splitting and array comparison
public class SplitTextIntoWordsComparison {
    // Find length without using String.length()
    public static int findLengthWithoutMethod(String text) {
        int count = 0; // Character counter
        try { // Probe indices until out of bounds
            while (true) { // Infinite loop until exception
                text.charAt(count); // Check character existence
                count++; // Advance count
            }
        } catch (StringIndexOutOfBoundsException e) { // End of string reached
            return count; // Return length
        }
    }

    // Split text into words using charAt() and space-index tracking (no String.split())
    public static String[] splitWordsManually(String text) {
        int length = findLengthWithoutMethod(text); // Compute text length manually
        if (length == 0) { // Handle empty input
            return new String[0]; // Return empty array
        }

        int spaceCount = 0; // Count space characters
        for (int i = 0; i < length; i++) { // First pass: count spaces
            if (text.charAt(i) == ' ') { // Space delimiter found
                spaceCount++; // Increment space count
            }
        }

        int[] spaceIndexes = new int[spaceCount]; // Store indexes of spaces
        int spacePos = 0; // Current index into spaceIndexes
        for (int i = 0; i < length; i++) { // Second pass: record space indexes
            if (text.charAt(i) == ' ') { // Space delimiter found
                spaceIndexes[spacePos++] = i; // Save index
            }
        }

        int wordCount = spaceCount + 1; // Number of segments separated by spaces
        String[] words = new String[wordCount]; // Allocate words array

        int start = 0; // Start index of current word
        for (int i = 0; i < spaceCount; i++) { // Extract words before each space
            int end = spaceIndexes[i]; // End boundary at space
            words[i] = extractSubstring(text, start, end); // Slice word
            start = end + 1; // Advance start past space
        }
        words[spaceCount] = extractSubstring(text, start, length); // Extract final word

        return words; // Return manually split words
    }

    // Helper to extract [start, end) slice using charAt()
    private static String extractSubstring(String text, int start, int end) {
        StringBuilder sb = new StringBuilder(Math.max(0, end - start)); // Pre-size buffer
        for (int i = start; i < end; i++) { // Copy characters in range
            sb.append(text.charAt(i)); // Append character
        }
        return sb.toString(); // Return word
    }

    // Compare two String arrays element-by-element
    public static boolean compareStringArrays(String[] first, String[] second) {
        if (first.length != second.length) { // Length mismatch
            return false; // Return false early
        }
        for (int i = 0; i < first.length; i++) { // Compare every entry
            if (!first[i].equals(second[i])) { // Word mismatch
                return false; // Return false early
            }
        }
        return true; // Arrays match
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter complete text: "); // Prompt for full line
        String text = scanner.nextLine(); // Read full line

        String[] manualWords = splitWordsManually(text); // Manual split
        String[] builtInWords = text.split(" "); // Built-in split by single space
        boolean arraysMatch = compareStringArrays(manualWords, builtInWords); // Compare arrays

        System.out.println("Manual split   : " + Arrays.toString(manualWords)); // Display manual words
        System.out.println("split(\" \")     : " + Arrays.toString(builtInWords)); // Display built-in words
        System.out.println("Arrays match   : " + arraysMatch); // Display match status

        scanner.close(); // Close Scanner to free memory
    }
}