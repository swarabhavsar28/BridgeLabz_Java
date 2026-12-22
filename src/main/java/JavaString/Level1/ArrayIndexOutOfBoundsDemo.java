package JavaString.Level1;

/*
8. Write a program to demonstrate ArrayIndexOutOfBoundsException.

Hint =>
a. Define a variable of array of names and take input from the user.
b. Write a method to generate the exception by accessing an index larger than the length of
   the array.
c. Write a method to demonstrate ArrayIndexOutOfBoundsException using a try-catch block
   handling ArrayIndexOutOfBoundsException and generic RuntimeException.
d. From main(), first call the method to generate the exception, then refactor/call the
   method to handle the RuntimeException.

Explanation =>
Reads a fixed-size array of names via Scanner, provides generateArrayIndexOutOfBoundsException()
to trigger an uncaught out-of-bounds read, and provides demonstrateHandledArrayIndexOutOfBoundsException()
to catch ArrayIndexOutOfBoundsException (and fallback RuntimeException) safely.

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container demonstrating uncaught and handled ArrayIndexOutOfBoundsException
public class ArrayIndexOutOfBoundsDemo {
    // Triggers an uncaught ArrayIndexOutOfBoundsException by reading past array length
    public static void generateArrayIndexOutOfBoundsException(String[] names) {
        System.out.println(names[names.length + 1]); // Index exceeds array bounds
    }

    // Catches ArrayIndexOutOfBoundsException and generic RuntimeException safely
    public static void demonstrateHandledArrayIndexOutOfBoundsException(String[] names) {
        try { // Guard out-of-bounds array access
            System.out.println(names[names.length + 1]); // Throws ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) { // Catch specific array bounds exception
            System.out.println("Caught ArrayIndexOutOfBoundsException: index out of range."); // Report error
        } catch (RuntimeException e) { // Fallback handler for any other runtime exception
            System.out.println("Caught RuntimeException: " + e.getMessage()); // Report fallback error
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        String[] names = new String[3]; // Array to hold 3 names
        for (int i = 0; i < names.length; i++) { // Read each name from user
            System.out.print("Enter name " + (i + 1) + ": "); // Prompt for name
            names[i] = scanner.next(); // Store name
        }

        // Step 1 (initial run before refactoring): uncomment to observe uncaught crash
        // generateArrayIndexOutOfBoundsException(names);

        // Step 2 (refactored): call the method that handles the RuntimeException
        demonstrateHandledArrayIndexOutOfBoundsException(names); // Display handled result

        scanner.close(); // Close Scanner to free memory
    }
}