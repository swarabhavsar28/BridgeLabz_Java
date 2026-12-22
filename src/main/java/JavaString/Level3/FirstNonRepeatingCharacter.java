package JavaString.Level3;

/*
3. Write a program to find the first non-repeating character in a string and show the result.

Hint =>
1. Non-repeating character is a character that occurs only once in the string.
2. Create a method to find the first non-repeating character in a string using the charAt() method
   and return the character:
   a. Create an int[256] array to store the frequency of ASCII characters.
   b. Loop through the text to compute character frequencies.
   c. Loop through the text again to return the first character with frequency == 1.
3. In main(), take user input, call the user-defined method, and display the result.

Explanation =>
Reads a line of text, counts occurrences of each ASCII character in a 256-slot frequency array
via charAt(), scans the string in order to find the first character with frequency 1, and prints
the character (or reports if none exists).

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for locating the first non-repeating character in a string
public class FirstNonRepeatingCharacter {
    private static final int ASCII_SIZE = 256; // Total ASCII character slots

    // Find the first non-repeating character using charAt(); returns '\0' if none exists
    public static char findFirstNonRepeating(String text) {
        int[] frequency = new int[ASCII_SIZE]; // Frequency table indexed by ASCII value

        for (int i = 0; i < text.length(); i++) { // First pass: count frequencies
            char ch = text.charAt(i); // Read character
            if (ch < ASCII_SIZE) { // Guard ASCII range
                frequency[ch]++; // Increment occurrence count
            }
        }

        for (int i = 0; i < text.length(); i++) { // Second pass: find first unique char
            char ch = text.charAt(i); // Read character
            if (ch < ASCII_SIZE && frequency[ch] == 1) { // Check single occurrence
                return ch; // Return first non-repeating character
            }
        }

        return '\0'; // Sentinel value indicating no non-repeating character
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter text: "); // Prompt for input string
        String text = scanner.nextLine(); // Read complete text

        char result = findFirstNonRepeating(text); // Locate first non-repeating character
        if (result != '\0') { // Found a non-repeating character
            System.out.println("First non-repeating character: '" + result + "'"); // Display character
        } else { // No non-repeating character found
            System.out.println("No non-repeating character found."); // Report result
        }

        scanner.close(); // Close Scanner to free memory
    }
}
