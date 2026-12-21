package JavaMethods.Level1;

/*
9. Write a program to take 2 numbers and print their quotient and reminder
Hint =>
a. Take user input as integer
b. Use division operator (/) for quotient and moduli operator (%) for reminder
c. Write Method to find the reminder and the quotient of a number
public static int[] findRemainderAndQuotient(int number, int divisor)

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool to read keyboard input

// Main container for the program
public class QuotientAndRemainderMethod {
    // Method returning {remainder, quotient}
    public static int[] findRemainderAndQuotient(int number, int divisor) {
        int remainder = number % divisor; // Compute remainder using modulo operator
        int quotient = number / divisor; // Compute quotient using integer division
        return new int[]{remainder, quotient}; // Return remainder at index 0, quotient at index 1
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter dividend (number): "); // Prompt for number
        int number = scanner.nextInt(); // Read number

        System.out.print("Enter divisor: "); // Prompt for divisor
        int divisor = scanner.nextInt(); // Read divisor

        if (divisor == 0) { // Guard against division by zero
            System.out.println("Cannot divide by zero."); // Report error
            scanner.close(); // Close Scanner before exiting
            return; // Stop early
        }

        int[] result = findRemainderAndQuotient(number, divisor); // Calculate remainder and quotient
        System.out.println("Quotient: " + result[1]); // Display quotient
        System.out.println("Remainder: " + result[0]); // Display remainder

        scanner.close(); // Close Scanner to free memory
    }
}
