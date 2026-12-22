package JavaString.Level3;

/*
4. Write a program to find the frequency of characters in a string using the charAt() method
and display the result.

Hint =>
1. Create a method to find the frequency of characters in a string using charAt() and return
   the characters and their frequencies in a 2D array:
   a. Create an int[256] array to store ASCII character frequencies.
   b. Loop through the text to compute frequencies.
   c. Create a 2D String array to store each character and its frequency.
   d. Loop through the text to populate unique characters and their frequencies.
2. In main(), take user input, call the user-defined method, and display the result.

Explanation =>
Reads a line of text, counts occurrences of each ASCII character with an int[256] array using
charAt(), builds a 2D String array of [character, frequency] pairs in order of first appearance,
and prints the result in a formatted table.

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for character frequency analysis using charAt()
public class CharacterFrequencyCharAt {
    private static final int ASCII_SIZE = 256; // Total ASCII character slots

    // Compute [character, frequency] pairs in a 2D String array using charAt()
    public static String[][] findCharacterFrequencies(String text) {
        int[] frequency = new int[ASCII_SIZE]; // Frequency table
        for (int i = 0; i < text.length(); i++) { // Count occurrences
            char ch = text.charAt(i); // Read character
            if (ch < ASCII_SIZE) { // Guard ASCII range
                frequency[ch]++; // Increment count
            }
        }

        int uniqueCount = 0; // Count distinct characters
        boolean[] seen = new boolean[ASCII_SIZE]; // Track already-counted characters
        for (int i = 0; i < text.length(); i++) { // Determine result row count
            char ch = text.charAt(i); // Read character
            if (ch < ASCII_SIZE && !seen[ch]) { // First occurrence
                seen[ch] = true; // Mark as seen
                uniqueCount++; // Increment unique count
            }
        }

        String[][] result = new String[uniqueCount][2]; // [char, frequency]
        boolean[] added = new boolean[ASCII_SIZE]; // Track added entries
        int row = 0; // Write cursor
        for (int i = 0; i < text.length(); i++) { // Populate in order of appearance
            char ch = text.charAt(i); // Read character
            if (ch < ASCII_SIZE && !added[ch]) { // Not yet recorded
                added[ch] = true; // Mark as added
                result[row][0] = String.valueOf(ch); // Store character
                result[row][1] = String.valueOf(frequency[ch]); // Store frequency
                row++; // Advance row
            }
        }

        return result; // Return 2D array
    }

    // Display [character, frequency] table
    public static void displayFrequencies(String[][] frequencies) {
        System.out.println("\nCharacter | Frequency"); // Table header
        System.out.println("----------+----------"); // Header divider
        for (String[] row : frequencies) { // Print each entry
            System.out.printf("'%s'       | %9s%n", row[0], row[1]); // Aligned row
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter text: "); // Prompt for input string
        String text = scanner.nextLine(); // Read complete text

        String[][] frequencies = findCharacterFrequencies(text); // Compute frequencies
        displayFrequencies(frequencies); // Display table

        scanner.close(); // Close Scanner to free memory
    }
}
