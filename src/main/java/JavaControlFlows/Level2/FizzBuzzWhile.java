package JavaControlFlows.Level2;

/*
6. Rewrite the program 5 FizzBuzz using while loop

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class FizzBuzzWhile {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a positive integer: "); // Ask the user for a number
        int number = scanner.nextInt(); // Save the whole number entered by the user

        if (number > 0) { // Make sure the input is a positive integer
            int i = 0; // Start counting from 0

            while (i <= number) { // Keep going until i passes the user's number
                if (i % 3 == 0 && i % 5 == 0) { // Check if divisible by both 3 and 5 first
                    System.out.println("FizzBuzz"); // Print FizzBuzz for multiples of both
                } else if (i % 3 == 0) { // Check if divisible by 3
                    System.out.println("Fizz"); // Print Fizz for multiples of 3
                } else if (i % 5 == 0) { // Check if divisible by 5
                    System.out.println("Buzz"); // Print Buzz for multiples of 5
                } else { // Handle all other numbers
                    System.out.println(i); // Print the number itself
                }
                i++; // Move to the next number
            }
        } else { // Run if the number is not positive
            System.out.println("Please enter a positive integer."); // Tell the user what input is expected
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
