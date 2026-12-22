package JavaString.Level2;

/*
5. Write a program to find vowels and consonants in a string and display the count of vowels
and consonants in the string.

Hint =>
a. Create a method to classify a character as "Vowel", "Consonant", or "Not a Letter".
   Convert uppercase ASCII letters ('A'-'Z') to lowercase ('a'-'z') using ASCII values.
b. Create a method to count vowels and consonants in a string using charAt() and return the
   counts in an int array [vowelCount, consonantCount].
c. In main(), take user input, call the methods, and display the results.

Explanation =>
Reads a line of text, normalizes uppercase ASCII letters to lowercase (+32), classifies each
character via charAt() into Vowel, Consonant, or Not a Letter, aggregates vowel and consonant
counts in a 2-element array, and displays the summary.

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for vowel and consonant classification and counting
public class VowelConsonantCounter {
    // Classify a single character as "Vowel", "Consonant", or "Not a Letter"
    public static String classifyCharacter(char ch) {
        char normalized = ch; // Working copy of character
        if (normalized >= 'A' && normalized <= 'Z') { // Convert uppercase ASCII to lowercase
            normalized = (char) (normalized + 32); // ASCII difference is 32
        }

        if (normalized >= 'a' && normalized <= 'z') { // Check ASCII letter range
            if (normalized == 'a' || normalized == 'e' || normalized == 'i'
                    || normalized == 'o' || normalized == 'u') { // Vowel check
                return "Vowel"; // Return vowel label
            }
            return "Consonant"; // Remaining ASCII letters are consonants
        }
        return "Not a Letter"; // Non-letter character
    }

    // Count vowels and consonants in a string; returns int[]{vowelCount, consonantCount}
    public static int[] countVowelsAndConsonants(String text) {
        int vowelCount = 0; // Vowel counter
        int consonantCount = 0; // Consonant counter

        for (int i = 0; i < text.length(); i++) { // Scan every character
            String category = classifyCharacter(text.charAt(i)); // Classify current char
            if ("Vowel".equals(category)) { // Increment vowels
                vowelCount++; // Add vowel
            } else if ("Consonant".equals(category)) { // Increment consonants
                consonantCount++; // Add consonant
            }
        }
        return new int[]{vowelCount, consonantCount}; // Return counts array
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter text: "); // Prompt for input string
        String text = scanner.nextLine(); // Read complete text

        int[] counts = countVowelsAndConsonants(text); // Compute counts
        System.out.println("Vowels    : " + counts[0]); // Display vowel count
        System.out.println("Consonants: " + counts[1]); // Display consonant count

        scanner.close(); // Close Scanner to free memory
    }
}