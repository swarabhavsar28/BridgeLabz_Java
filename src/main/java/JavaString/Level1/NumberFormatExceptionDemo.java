package JavaString.Level1;

/*
7. Write a program to demonstrate NumberFormatException.

Hint =>
1. Define a variable to take user input as a String.
2. Use Integer.parseInt() to parse the text into an int (throws NumberFormatException if non-numeric).
3. Write a method to generate the exception by calling Integer.parseInt(text) without handling it.
4. Write a method to demonstrate NumberFormatException using try-catch for NumberFormatException
   and a fallback catch for generic RuntimeException.
5. From main(), first call the method that generates the exception, then refactor/call the
   method that handles the RuntimeException.

Explanation =>
Reads a String token via Scanner, provides generateNumberFormatException() to trigger an
uncaught parsing crash, and provides demonstrateHandledNumberFormatException() to catch
NumberFormatException (and generic RuntimeException) safely.

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container demonstrating uncaught and handled NumberFormatException
public class NumberFormatExceptionDemo {
    // Triggers an uncaught NumberFormatException via Integer.parseInt()
    public static void generateNumberFormatException(String text) {
        int value = Integer.parseInt(text); // Throws NumberFormatException if text is not a valid int
        System.out.println("Parsed number: " + value); // Printed only when parsing succeeds
    }

    // Catches NumberFormatException and generic RuntimeException safely
    public static void demonstrateHandledNumberFormatException(String text) {
        try { // Guard integer parsing
            int value = Integer.parseInt(text); // May throw NumberFormatException
            System.out.println("Parsed number: " + value); // Display parsed value
        } catch (NumberFormatException e) { // Catch specific parsing error
            System.out.println("Caught NumberFormatException: '" + text + "' is not a valid integer."); // Report error
        } catch (RuntimeException e) { // Fallback handler for any other runtime exception
            System.out.println("Caught RuntimeException: " + e.getMessage()); // Report fallback error
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter text to parse as an integer: "); // Prompt for input
        String text = scanner.next(); // Read string token

        // Step 1 (initial run before refactoring): uncomment to observe uncaught crash
        // generateNumberFormatException(text);

        // Step 2 (refactored): call the method that handles the RuntimeException
        demonstrateHandledNumberFormatException(text); // Display handled result

        scanner.close(); // Close Scanner to free memory
    }
}
