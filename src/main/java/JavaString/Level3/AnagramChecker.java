package JavaString.Level3;

/*
8. Write a program to check if two texts are anagrams and display the result.

Hint =>
1. An anagram is a word or phrase formed by rearranging the same letters.
2. Write a method to check if two texts are anagrams:
   a. Check if the lengths of the two texts are equal.
   b. Create frequency arrays for both texts.
   c. Count character frequencies using loops.
   d. Compare both frequency arrays; return false on any mismatch.
3. In main(), take user input, call the method, and display the result.

Explanation =>
Reads two strings from the user, verifies equal lengths, builds ASCII frequency arrays for both
texts, compares all 256 frequency slots, and prints whether the two texts are anagrams.

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for checking whether two strings are anagrams
public class AnagramChecker {
    private static final int ASCII_SIZE = 256; // Total ASCII character slots

    // Check if two texts are anagrams by comparing character frequencies
    public static boolean areAnagrams(String first, String second) {
        if (first.length() != second.length()) { // Different lengths cannot be anagrams
            return false; // Return false early
        }

        int[] freqFirst = new int[ASCII_SIZE]; // Frequency array for first string
        int[] freqSecond = new int[ASCII_SIZE]; // Frequency array for second string

        for (int i = 0; i < first.length(); i++) { // Count frequencies in both strings
            char c1 = first.charAt(i); // Character from first text
            char c2 = second.charAt(i); // Character from second text
            if (c1 < ASCII_SIZE) { // Guard ASCII range
                freqFirst[c1]++; // Increment first frequency
            }
            if (c2 < ASCII_SIZE) { // Guard ASCII range
                freqSecond[c2]++; // Increment second frequency
            }
        }

        for (int i = 0; i < ASCII_SIZE; i++) { // Compare all frequency buckets
            if (freqFirst[i] != freqSecond[i]) { // Frequency mismatch
                return false; // Not anagrams
            }
        }

        return true; // All character frequencies match
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter first text : "); // Prompt first string
        String first = scanner.nextLine(); // Read first text

        System.out.print("Enter second text: "); // Prompt second string
        String second = scanner.nextLine(); // Read second text

        boolean result = areAnagrams(first, second); // Check anagram property
        System.out.println("Are anagrams: " + result); // Display result

        scanner.close(); // Close Scanner to free memory
    }
}
