package JavaString.Level3;

/*
6. Write a program to find the frequency of characters in a string using nested loops and
display the result.

Hint =>
1. Create a method to find the frequency of characters in a string and return the characters and
   their frequencies in a 1D String array:
   a. Create a char array via toCharArray() and an int frequency array.
   b. Use nested loops: initialize each character's frequency to 1; in the inner loop, increment
      frequency on duplicates and mark duplicate characters as '0' to skip recounting.
   c. Build a 1D String array storing each character and its frequency.
2. In main(), take user input, call the method, and display the result.

Explanation =>
Converts the input text to a char array, counts duplicates with nested loops while marking
counted duplicates as '0', packs each non-skipped entry into a formatted 1D String array,
and prints the frequencies.

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for character frequency analysis using nested loops
public class CharacterFrequencyNestedLoops {
    // Compute character frequencies using nested loops -> 1D String array of "char : count"
    public static String[] findFrequenciesNestedLoops(String text) {
        char[] chars = text.toCharArray(); // Convert text to mutable char array
        int[] frequency = new int[chars.length]; // Parallel frequency array

        for (int i = 0; i < chars.length; i++) { // Outer loop: each character
            if (chars[i] == '0') { // Skip already-counted duplicates
                continue; // Move to next index
            }
            frequency[i] = 1; // Initialize frequency to 1
            for (int j = i + 1; j < chars.length; j++) { // Inner loop: scan remaining chars
                if (chars[i] == chars[j]) { // Duplicate found
                    frequency[i]++; // Increment frequency
                    chars[j] = '0'; // Mark duplicate to avoid recounting
                }
            }
        }

        int validCount = 0; // Count non-skipped entries
        for (char ch : chars) { // Count active characters
            if (ch != '0') { // Not marked as duplicate
                validCount++; // Increment result size
            }
        }

        String[] result = new String[validCount]; // Exact-sized 1D String array
        int pos = 0; // Write cursor
        for (int i = 0; i < chars.length; i++) { // Populate formatted entries
            if (chars[i] != '0') { // Active character
                result[pos++] = "'" + chars[i] + "' : " + frequency[i]; // Store entry
            }
        }

        return result; // Return 1D result array
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter text: "); // Prompt for input string
        String text = scanner.nextLine(); // Read complete text

        String[] frequencies = findFrequenciesNestedLoops(text); // Compute frequencies
        System.out.println("\nCharacter Frequencies:"); // Heading
        for (String entry : frequencies) { // Print each entry
            System.out.println(entry); // Display formatted count
        }

        scanner.close(); // Close Scanner to free memory
    }
}
