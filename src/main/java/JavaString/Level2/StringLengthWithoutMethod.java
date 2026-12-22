package JavaString.Level2;

/*
1. Write a program to find and return the length of a string without using the length() method.

Hint =>
a. Take user input using the Scanner next() method.
b. Create a method to find and return a string's length without using the built-in length()
   method by counting characters in an infinite loop until charAt() throws
   StringIndexOutOfBoundsException, catching it, and returning the count.
c. Call both the user-defined method and String.length() from main() and display the results.

Explanation =>
Reads a single token via Scanner.next(), counts characters with charAt() inside a try-catch
loop until out-of-bounds, compares against String.length(), and prints both values.

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for custom string length calculation
public class StringLengthWithoutMethod {
    // Compute string length without calling String.length()
    public static int findLengthWithoutMethod(String text) {
        int count = 0; // Character counter
        try { // Loop until charAt() exceeds valid indices
            while (true) { // Infinite loop terminated by exception
                text.charAt(count); // Probe character at current index
                count++; // Increment valid character count
            }
        } catch (StringIndexOutOfBoundsException e) { // Expected termination at end of string
            return count; // Return total measured length
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter a string: "); // Prompt for input text
        String text = scanner.next(); // Read string token

        int customLength = findLengthWithoutMethod(text); // Custom length check
        int builtInLength = text.length(); // Built-in length check

        System.out.println("Custom length   : " + customLength); // Display custom result
        System.out.println("Built-in length : " + builtInLength); // Display built-in result
        System.out.println("Lengths match   : " + (customLength == builtInLength)); // Confirm agreement

        scanner.close(); // Close Scanner to free memory
    }
}