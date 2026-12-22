package JavaString.Level2;

/*
4. Write a program to split the text into words and find the shortest and longest strings in a
given text.

Hint =>
a. Take user input using the Scanner nextLine() method.
b. Create a method to split the text into words using charAt() without using String.split() and
   return the words.
c. Create a method to find and return a string's length without using String.length().
d. Create a method to take the word array and return a 2D String array of [word, String.valueOf(length)].
e. Create a method that takes the 2D array of words and lengths and returns the shortest and
   longest string indexes (or lengths) in a 1D int array.
f. Call the user-defined methods from main() and display the result.

Explanation =>
Reads a full line of text, measures lengths via exception-terminated charAt() counting, splits
words manually using space boundaries, builds a 2D [word, length] String table, locates the
shortest and longest word indexes in a 1D int array, and prints both words with their lengths.

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for finding shortest and longest words in a given text
public class ShortestLongestWordFinder {
    // Find length without calling String.length()
    public static int findLengthWithoutMethod(String text) {
        int count = 0; // Character counter
        try { // Probe characters until out of bounds
            while (true) { // Infinite loop stopped by exception
                text.charAt(count); // Check character at current index
                count++; // Advance count
            }
        } catch (StringIndexOutOfBoundsException e) { // End of string reached
            return count; // Return length
        }
    }

    // Helper to extract [start, end) slice using charAt()
    private static String extractSubstring(String text, int start, int end) {
        StringBuilder sb = new StringBuilder(Math.max(0, end - start)); // Pre-size buffer
        for (int i = start; i < end; i++) { // Copy characters in range
            sb.append(text.charAt(i)); // Append character
        }
        return sb.toString(); // Return extracted word
    }

    // Split text into words using charAt() and space indexes (no String.split())
    public static String[] splitWordsManually(String text) {
        int length = findLengthWithoutMethod(text); // Compute text length manually
        if (length == 0) { // Empty input check
            return new String[0]; // Return empty array
        }

        int spaceCount = 0; // Count space characters
        for (int i = 0; i < length; i++) { // First pass: count spaces
            if (text.charAt(i) == ' ') { // Space delimiter
                spaceCount++; // Increment count
            }
        }

        int[] spaceIndexes = new int[spaceCount]; // Store space positions
        int pos = 0; // Write cursor
        for (int i = 0; i < length; i++) { // Second pass: record space indexes
            if (text.charAt(i) == ' ') { // Space delimiter
                spaceIndexes[pos++] = i; // Save index
            }
        }

        String[] words = new String[spaceCount + 1]; // Allocate words array
        int start = 0; // Start of current word
        for (int i = 0; i < spaceCount; i++) { // Slice words before each space
            int end = spaceIndexes[i]; // End at space
            words[i] = extractSubstring(text, start, end); // Extract word
            start = end + 1; // Advance past space
        }
        words[spaceCount] = extractSubstring(text, start, length); // Extract final word

        return words; // Return words array
    }

    // Build 2D String array of [word, String.valueOf(length)]
    public static String[][] buildWordsWithLengthsTable(String[] words) {
        String[][] table = new String[words.length][2]; // Rows = word count, Cols = [word, lengthStr]
        for (int i = 0; i < words.length; i++) { // Populate each row
            int len = findLengthWithoutMethod(words[i]); // Measure length without length()
            table[i][0] = words[i]; // Store word
            table[i][1] = String.valueOf(len); // Store length as String
        }
        return table; // Return 2D table
    }

    // Find shortest and longest word indexes from the 2D [word, lengthStr] array -> int[]{shortestIdx, longestIdx}
    public static int[] findShortestAndLongestIndexes(String[][] table) {
        int shortestIdx = 0; // Index of shortest word
        int longestIdx = 0; // Index of longest word
        int shortestLen = Integer.parseInt(table[0][1]); // Initial minimum length
        int longestLen = Integer.parseInt(table[0][1]); // Initial maximum length

        for (int i = 1; i < table.length; i++) { // Scan remaining words
            int currentLen = Integer.parseInt(table[i][1]); // Convert stored length
            if (currentLen < shortestLen) { // Found shorter word
                shortestLen = currentLen; // Update min length
                shortestIdx = i; // Update min index
            }
            if (currentLen > longestLen) { // Found longer word
                longestLen = currentLen; // Update max length
                longestIdx = i; // Update max index
            }
        }
        return new int[]{shortestIdx, longestIdx}; // Return index pair
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter complete text: "); // Prompt for full line
        String text = scanner.nextLine(); // Read input line

        String[] words = splitWordsManually(text); // Split manually
        if (words.length == 0) { // Guard empty input
            System.out.println("No words found in the input."); // Report empty input
            scanner.close(); // Close Scanner before exiting
            return; // Stop early
        }

        String[][] table = buildWordsWithLengthsTable(words); // Create 2D [word, length] table
        int[] bounds = findShortestAndLongestIndexes(table); // Find shortest & longest indexes

        String shortestWord = table[bounds[0]][0]; // Shortest word
        int shortestLen = Integer.parseInt(table[bounds[0]][1]); // Shortest length
        String longestWord = table[bounds[1]][0]; // Longest word
        int longestLen = Integer.parseInt(table[bounds[1]][1]); // Longest length

        System.out.println("\nShortest string: \"" + shortestWord + "\" (length: " + shortestLen + ")"); // Print shortest
        System.out.println("Longest string : \"" + longestWord + "\" (length: " + longestLen + ")"); // Print longest

        scanner.close(); // Close Scanner to free memory
    }
}
