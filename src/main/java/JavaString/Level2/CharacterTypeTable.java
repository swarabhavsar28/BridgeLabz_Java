package JavaString.Level2;

/*
6. Write a program to find vowels and consonants in a string and display the character type -
Vowel, Consonant, or Not a Letter.

Hint =>
a. Create a method to classify a character as "Vowel", "Consonant", or "Not a Letter" by
   converting uppercase ASCII letters to lowercase using ASCII values (+32).
b. Create a method to inspect a string using charAt() and return a 2D String array of
   [character, type] for each character.
c. Create a method to display the 2D String array in a tabular format.
d. In main(), take user input, call the methods, and display the result.

Explanation =>
Reads a full line of text, classifies each character via ASCII normalization and charAt(),
stores [char, type] pairs in a 2D String array, and prints the classification table.

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for character-by-character vowel/consonant classification table
public class CharacterTypeTable {
    // Classify a single character as "Vowel", "Consonant", or "Not a Letter"
    public static String classifyCharacter(char ch) {
        char normalized = ch; // Working copy of character
        if (normalized >= 'A' && normalized <= 'Z') { // Convert uppercase ASCII to lowercase
            normalized = (char) (normalized + 32); // ASCII difference is 32
        }

        if (normalized >= 'a' && normalized <= 'z') { // ASCII letter range
            if (normalized == 'a' || normalized == 'e' || normalized == 'i'
                    || normalized == 'o' || normalized == 'u') { // Vowel check
                return "Vowel"; // Vowel classification
            }
            return "Consonant"; // Consonant classification
        }
        return "Not a Letter"; // Non-letter classification
    }

    // Build a 2D String array of [character, type] for every character in text
    public static String[][] analyzeCharacters(String text) {
        String[][] table = new String[text.length()][2]; // Rows = char count, Cols = [char, type]
        for (int i = 0; i < text.length(); i++) { // Scan each character
            char ch = text.charAt(i); // Read character
            table[i][0] = String.valueOf(ch); // Store character as String
            table[i][1] = classifyCharacter(ch); // Store classification
        }
        return table; // Return 2D classification table
    }

    // Display the 2D String array in a tabular format
    public static void displayTabularResult(String[][] table) {
        System.out.println("\nIndex | Character | Type"); // Table header
        System.out.println("------+-----------+-------------"); // Header separator
        for (int i = 0; i < table.length; i++) { // Print each row
            System.out.printf("%5d | %9s | %s%n", i, table[i][0], table[i][1]); // Aligned output row
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter text: "); // Prompt for full line
        String text = scanner.nextLine(); // Read input string

        String[][] table = analyzeCharacters(text); // Build 2D [char, type] table
        displayTabularResult(table); // Display formatted table

        scanner.close(); // Close Scanner to free memory
    }
}