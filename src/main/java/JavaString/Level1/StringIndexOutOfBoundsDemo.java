package JavaString.Level1;

/*
5. Write a program to demonstrate StringIndexOutOfBoundsException.

Hint =>
a. Define a variable of type String and take user input to assign a value.
b. Write a method to generate the exception by accessing an index via charAt() beyond the
   length of the String.
c. Write a method to demonstrate StringIndexOutOfBoundsException using a try-catch block
   while accessing charAt() beyond the length of the String.
d. From main(), first call the method to generate the exception, then refactor/call the
   method to handle the RuntimeException.

Explanation =>
Reads a String token from the user, provides generateStringIndexOutOfBoundsException() to trigger
an uncaught out-of-bounds access, and provides demonstrateHandledStringIndexOutOfBoundsException()
to catch and report the RuntimeException safely.

* Author: Swara Bhavsar
* Date: 21-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container demonstrating uncaught and handled StringIndexOutOfBoundsException
public class StringIndexOutOfBoundsDemo {
    // Triggers an uncaught StringIndexOutOfBoundsException via charAt()
    public static void generateStringIndexOutOfBoundsException(String text) {
        System.out.println(text.charAt(text.length() + 1)); // Index exceeds string length
    }

    // Catches and handles StringIndexOutOfBoundsException safely
    public static void demonstrateHandledStringIndexOutOfBoundsException(String text) {
        try { // Guard out-of-bounds character access
            System.out.println(text.charAt(text.length() + 1)); // Throws StringIndexOutOfBoundsException
        } catch (StringIndexOutOfBoundsException e) { // Catch specific runtime exception
            System.out.println("Caught StringIndexOutOfBoundsException: " + e.getMessage()); // Report error cleanly
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter a string: "); // Prompt for input text
        String text = scanner.next(); // Read string token

        // Step 1 (initial run before refactoring): uncomment to observe uncaught crash
        // generateStringIndexOutOfBoundsException(text);

        // Step 2 (refactored): call the method that handles the RuntimeException
        demonstrateHandledStringIndexOutOfBoundsException(text); // Display handled result

        scanner.close(); // Close Scanner to free memory
    }
}