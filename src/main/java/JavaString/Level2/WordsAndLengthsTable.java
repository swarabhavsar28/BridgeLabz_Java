package JavaString.Level2;

/*
3. Write a program to split the text into words and return the words along with their lengths in a 2D array.

Hint =>
1. Take user input using the Scanner nextLine() method.
2. Create a method to split the text into words using charAt() without using String.split() and return the words.
3. Create a method to find and return a string's length without using String.length().
4. Create a method to take the word array and return a 2D String array of [word, String.valueOf(length)].
5. In main(), call the user-defined methods and display the result in a tabular format, converting the
   length back from String to Integer during display.

Explanation =>
Reads a full line of text, measures string lengths via exception-terminated charAt() counting,
splits words manually using space boundaries, builds a [wordCount][2] String table with
String.valueOf(), and prints a formatted table using Integer.parseInt() for display.

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for splitting text into words and pairing each word with its length in a 2D array
public class WordsAndLengthsTable {
    // Find length without using String.length()
    public static int findLengthWithoutMethod(String text) {
        int count = 0; // Character counter
        try { // Probe indices until out of bounds
            while (true) { // Infinite loop terminated by exception
                text.charAt(count); // Verify character exists at current index
                count++; // Increment count
            }
        } catch (StringIndexOutOfBoundsException e) { // End of string reached
            return count; // Return measured length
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
        if (length == 0) { // Empty input guard
            return new String[0]; // Return empty array
        }

        int spaceCount = 0; // Count spaces in text
        for (int i = 0; i < length; i++) { // First pass: count spaces
            if (text.charAt(i) == ' ') { // Space delimiter
                spaceCount++; // Increment space count
            }
        }

        int[] spaceIndexes = new int[spaceCount]; // Store indexes of spaces
        int spacePos = 0; // Current write position
        for (int i = 0; i < length; i++) { // Second pass: record space indexes
            if (text.charAt(i) == ' ') { // Space delimiter
                spaceIndexes[spacePos++] = i; // Store index
            }
        }

        int wordCount = spaceCount + 1; // Total words separated by spaces
        String[] words = new String[wordCount]; // Allocate words array

        int start = 0; // Start boundary of current word
        for (int i = 0; i < spaceCount; i++) { // Extract words before each space
            int end = spaceIndexes[i]; // End boundary at space
            words[i] = extractSubstring(text, start, end); // Slice word
            start = end + 1; // Move start past space
        }
        words[spaceCount] = extractSubstring(text, start, length); // Slice final word

        return words; // Return word array
    }

    // Build a 2D String array of [word, String.valueOf(length)] for each word
    public static String[][] buildWordsWithLengthsTable(String[] words) {
        String[][] table = new String[words.length][2]; // Rows = word count, Cols = [word, lengthStr]
        for (int i = 0; i < words.length; i++) { // Populate each row
            String word = words[i]; // Current word
            int length = findLengthWithoutMethod(word); // Compute length without length()
            table[i][0] = word; // Store word
            table[i][1] = String.valueOf(length); // Store length as String
        }
        return table; // Return 2D String array
    }

    // Display the 2D array in a tabular format, parsing length from String to Integer
    public static void displayTabularResult(String[][] table) {
        System.out.println("\nWord                 | Length"); // Table header
        System.out.println("---------------------+-------"); // Header divider

        for (String[] row : table) { // Iterate each [word, lengthStr] entry
            String word = row[0]; // Word text
            Integer lengthValue = Integer.valueOf(row[1]); // Convert String length back to Integer
            System.out.printf("%-20s | %6d%n", word, lengthValue); // Print aligned row
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter complete text: "); // Prompt for full line
        String text = scanner.nextLine(); // Read input line

        String[] words = splitWordsManually(text); // Split into words without split()
        String[][] wordsWithLengths = buildWordsWithLengthsTable(words); // Create 2D String array
        displayTabularResult(wordsWithLengths); // Display tabular result

        scanner.close(); // Close Scanner to free memory
    }
}
