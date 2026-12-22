package JavaString.Level1;

/*
3. Write a program to return all the characters in a string using a user-defined method,
compare the result with the String built-in toCharArray() method, and display the result.

Hint =>
a. Take user input using the Scanner next() method into a String variable.
b. Write a method to return the characters in a string without using toCharArray().
c. Write a method to compare two char arrays and return a boolean result.
d. In main(), call both methods, compare the two arrays, and display the result.

Explanation =>
Reads a word using Scanner.next(), extracts characters via charAt() into a new char[] array,
compares it element-by-element against String.toCharArray(), and prints both arrays and the match result.

* Author: Swara Bhavsar
* Date: 21-12-2026
*/
import java.util.Arrays; // Bring in Arrays utility for clean printing
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for custom character extraction and array comparison
public class StringToCharArrayComparison {
    // Extract characters into a char[] using charAt() instead of toCharArray()
    public static char[] extractCharsManually(String text) {
        char[] chars = new char[text.length()]; // Allocate exact array length
        for (int i = 0; i < text.length(); i++) { // Copy each character
            chars[i] = text.charAt(i); // Store character at index i
        }
        return chars; // Return extracted array
    }

    // Compare two char arrays for element-by-element equality
    public static boolean compareCharArrays(char[] first, char[] second) {
        if (first.length != second.length) { // Length mismatch
            return false; // Return false early
        }
        for (int i = 0; i < first.length; i++) { // Compare every index
            if (first[i] != second[i]) { // Mismatch found
                return false; // Return false early
            }
        }
        return true; // Arrays are identical
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter text: "); // Prompt for text
        String text = scanner.next(); // Read text token

        char[] customChars = extractCharsManually(text); // User-defined extraction
        char[] builtInChars = text.toCharArray(); // Built-in toCharArray()
        boolean arraysMatch = compareCharArrays(customChars, builtInChars); // Compare arrays

        System.out.println("Manual char[] : " + Arrays.toString(customChars)); // Print manual array
        System.out.println("toCharArray() : " + Arrays.toString(builtInChars)); // Print built-in array
        System.out.println("Arrays are equal: " + arraysMatch); // Print comparison result

        scanner.close(); // Close Scanner to free memory
    }
}
