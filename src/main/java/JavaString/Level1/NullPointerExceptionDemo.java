package JavaString.Level1;

/*
4. Write a program to demonstrate NullPointerException.

Hint =>
1. Write a method to generate the exception by initializing a String variable to null and calling a String method on it.
2. Write a method to demonstrate NullPointerException using a try-catch block around a String method call on a null reference.
3. From main(), first call the method that generates the exception, then refactor the code to call the method that handles the RuntimeException.

Explanation =>
Defines two static methods: generateNullPointerException() triggers an uncaught NullPointerException via
text.length(), and demonstrateHandledNullPointerException() catches and logs the RuntimeException safely.
In main(), the uncaught call is commented out after initial verification so the refactored handled call runs.

* Author: Swara Bhavsar
* Date: 21-12-2026
*/

// Main container demonstrating uncaught and handled NullPointerException behavior
public class NullPointerExceptionDemo {
    // Generates an uncaught NullPointerException by invoking a String method on null
    public static void generateNullPointerException() {
        String text = null; // Explicitly null reference
        System.out.println(text.length()); // Throws NullPointerException at runtime
    }

    // Demonstrates catching and handling NullPointerException (a RuntimeException)
    public static void demonstrateHandledNullPointerException() {
        String text = null; // Explicitly null reference
        try { // Guard code that dereferences text
            System.out.println(text.length()); // Triggers NullPointerException
        } catch (NullPointerException e) { // Catch specific runtime exception
            System.out.println("Caught NullPointerException: cannot invoke length() on null text."); // Report error cleanly
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        // Step 1 (initial run before refactoring): uncomment to observe uncaught crash
        // generateNullPointerException();

        // Step 2 (refactored): invoke the method that safely handles the RuntimeException
        demonstrateHandledNullPointerException(); // Display handled output
    }
}