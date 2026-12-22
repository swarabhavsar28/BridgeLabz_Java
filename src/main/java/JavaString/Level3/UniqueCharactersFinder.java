package JavaString.Level3;

/*
2. Find unique characters in a string using the charAt() method and display the result.

Hint =>
1. Create a method to find the length of the text without using String.length().
2. Create a method to find unique characters using charAt() and return them as a 1D array:
   a. Allocate a temporary char array of size equal to the text length.
   b. Use nested loops to check whether each character has already appeared earlier; if unique,
      store it in the result array.
   c. Copy the unique characters into a snugly sized 1D char array and return it.
3. In main(), read user input, call the methods, and display the unique characters.

Explanation =>
Reads a line of text via Scanner, measures its length using an exception-terminated charAt()
loop without String.length(), collects first-seen characters into a trimmed char[] array, and
prints the result.

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Arrays; // Bring in Arrays utility for clean array display
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for extracting unique characters from a string using charAt()
public class UniqueCharactersFinder {
    // 1. Find string length without calling String.length()
    public static int findLengthWithoutMethod(String text) {
        int count = 0; // Character counter
        try { // Probe indices until out of bounds
            while (true) { // Loop terminates on StringIndexOutOfBoundsException
                text.charAt(count); // Check character at current index
                count++; // Increment count
            }
        } catch (StringIndexOutOfBoundsException e) { // Reached end of text
            return count; // Return measured length
        }
    }

    // 2. Find unique characters in order of first appearance using charAt()
    public static char[] findUniqueCharacters(String text) {
        int length = findLengthWithoutMethod(text); // Measure text length manually
        char[] candidates = new char[length]; // Temporary buffer for unique characters
        int uniqueCount = 0; // Number of unique characters found

        for (int i = 0; i < length; i++) { // Outer loop: inspect each character
            char current = text.charAt(i); // Current character
            boolean isDuplicate = false; // Track if already seen

            for (int j = 0; j < i; j++) { // Inner loop: compare against previous characters
                if (text.charAt(j) == current) { // Duplicate found earlier
                    isDuplicate = true; // Mark as non-unique
                    break; // Stop inner scan early
                }
            }

            if (!isDuplicate) { // Store first occurrence
                candidates[uniqueCount++] = current; // Append to candidates
            }
        }

        char[] uniqueChars = new char[uniqueCount]; // Exact-sized result array
        for (int i = 0; i < uniqueCount; i++) { // Copy unique characters
            uniqueChars[i] = candidates[i]; // Transfer entry
        }
        return uniqueChars; // Return 1D unique char array
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter text: "); // Prompt for input string
        String text = scanner.nextLine(); // Read complete text

        char[] uniqueChars = findUniqueCharacters(text); // Extract unique characters
        System.out.println("Unique characters (" + uniqueChars.length + "): " + Arrays.toString(uniqueChars)); // Display result

        scanner.close(); // Close Scanner to free memory
    }
}
