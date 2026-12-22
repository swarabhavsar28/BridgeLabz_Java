package JavaString.Level3;

/*
5. Write a program to find the frequency of characters in a string using unique characters and
display the result.

Hint =>
1. Create a method to find unique characters in a string using charAt() and return them as a
   1D array using nested loops.
2. Create a method to find the frequency of characters in a string and return the characters and
   their frequencies in a 2D String array using an int[256] ASCII frequency array and the
   uniqueCharacters() method.
3. In main(), take user input, call the user-defined methods, and display the result.

Explanation =>
Extracts unique characters via nested charAt() loops, counts ASCII character frequencies in an
int[256] array, pairs each unique character with its count in a 2D String array, and displays
the frequency table.

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for character frequency analysis powered by unique-character extraction
public class CharacterFrequencyViaUnique {
    private static final int ASCII_SIZE = 256; // Total ASCII character slots

    // Extract unique characters using nested loops and charAt()
    public static char[] uniqueCharacters(String text) {
        char[] temp = new char[text.length()]; // Temporary buffer
        int uniqueCount = 0; // Count of unique characters

        for (int i = 0; i < text.length(); i++) { // Outer loop: each character
            char current = text.charAt(i); // Read current char
            boolean duplicate = false; // Duplicate flag

            for (int j = 0; j < i; j++) { // Inner loop: check prior characters
                if (text.charAt(j) == current) { // Already appeared
                    duplicate = true; // Flag duplicate
                    break; // Stop inner scan
                }
            }

            if (!duplicate) { // Record first occurrence
                temp[uniqueCount++] = current; // Append unique char
            }
        }

        char[] unique = new char[uniqueCount]; // Exact-sized result array
        for (int i = 0; i < uniqueCount; i++) { // Copy unique characters
            unique[i] = temp[i]; // Transfer char
        }
        return unique; // Return 1D unique array
    }

    // Build 2D String array of [uniqueChar, frequency] using int[256] frequencies
    public static String[][] findFrequenciesUsingUnique(String text) {
        int[] frequency = new int[ASCII_SIZE]; // ASCII frequency table
        for (int i = 0; i < text.length(); i++) { // Count occurrences
            char ch = text.charAt(i); // Read character
            if (ch < ASCII_SIZE) { // Guard ASCII range
                frequency[ch]++; // Increment count
            }
        }

        char[] unique = uniqueCharacters(text); // Retrieve unique characters
        String[][] result = new String[unique.length][2]; // [char, frequency]

        for (int i = 0; i < unique.length; i++) { // Map unique chars to counts
            char ch = unique[i]; // Current unique char
            result[i][0] = String.valueOf(ch); // Store character
            result[i][1] = (ch < ASCII_SIZE) ? String.valueOf(frequency[ch]) : "0"; // Store count
        }

        return result; // Return 2D array
    }

    // Display 2D [character, frequency] table
    public static void displayFrequencies(String[][] frequencies) {
        System.out.println("\nCharacter | Frequency"); // Header
        System.out.println("----------+----------"); // Divider
        for (String[] row : frequencies) { // Print each row
            System.out.printf("'%s'       | %9s%n", row[0], row[1]); // Aligned row
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter text: "); // Prompt for input string
        String text = scanner.nextLine(); // Read complete text

        String[][] frequencies = findFrequenciesUsingUnique(text); // Compute frequencies
        displayFrequencies(frequencies); // Display table

        scanner.close(); // Close Scanner to free memory
    }
}
