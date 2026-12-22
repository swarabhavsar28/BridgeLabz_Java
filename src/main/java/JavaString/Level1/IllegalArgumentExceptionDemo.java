package JavaString.Level1;

/*
6. Write a program to demonstrate IllegalArgumentException.

Hint =>
a. Define a variable of type String and take user input to assign a value.
b. Write a method to generate the exception using substring() with start index greater than
   end index.
c. Write a method to demonstrate IllegalArgumentException using substring() with start > end,
   handling IllegalArgumentException and generic RuntimeException in try-catch blocks.
d. From main(), first call the method to generate the exception, then refactor/call the
   method to handle the RuntimeException.

Explanation =>
Reads a String token from the user, uses generateIllegalArgumentException() to trigger an
uncaught substring() range error, and uses demonstrateHandledIllegalArgumentException() to
catch IllegalArgumentException (and fallback RuntimeException) without crashing.

* Author: Swara Bhavsar
* Date: 21-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container demonstrating uncaught and handled IllegalArgumentException
public class IllegalArgumentExceptionDemo {
    // Triggers an uncaught IllegalArgumentException via substring(start, end) with start > end
    public static void generateIllegalArgumentException(String text) {
        int start = Math.max(1, text.length() - 1); // Ensure start is > 0
        int end = 0; // Intentionally smaller than start
        System.out.println(text.substring(start, end)); // Throws IllegalArgumentException
    }

    // Catches IllegalArgumentException and generic RuntimeException safely
    public static void demonstrateHandledIllegalArgumentException(String text) {
        int start = Math.max(1, text.length() - 1); // Ensure start is > 0
        int end = 0; // Intentionally smaller than start
        try { // Guard invalid substring bounds
            System.out.println(text.substring(start, end)); // Triggers IllegalArgumentException
        } catch (IllegalArgumentException e) { // Catch specific invalid-argument exception
            System.out.println("Caught IllegalArgumentException: " + e.getMessage()); // Report error
        } catch (RuntimeException e) { // Fallback handler for any other runtime exception
            System.out.println("Caught RuntimeException: " + e.getMessage()); // Report fallback error
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter a string: "); // Prompt for input text
        String text = scanner.next(); // Read string token

        // Step 1 (initial run before refactoring): uncomment to observe uncaught crash
        // generateIllegalArgumentException(text);

        // Step 2 (refactored): call the method that handles the RuntimeException
        demonstrateHandledIllegalArgumentException(text); // Display handled result

        scanner.close(); // Close Scanner to free memory
    }
}