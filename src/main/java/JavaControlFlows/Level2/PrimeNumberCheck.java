package JavaControlFlows.Level2;

/*
4. Write a Program to check if the given number is a prime number or not

Hint =>
a. A number that can be divided exactly only by itself and 1 are Prime Numbers,
b. Prime Numbers checks are done for numbers greater than 1
c. Loop through all the numbers from 2 to the user input number and check if the reminder is zero. If the reminder is zero break out from the loop as the number is divisible by some other number and is not a prime number.
d. Use isPrime boolean variable to store the result

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class PrimeNumberCheck {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a number: "); // Ask the user for a whole number
        int number = scanner.nextInt(); // Save the number entered by the user

        boolean isPrime = number > 1; // Only numbers greater than 1 can be prime

        for (int i = 2; i < number; i++) { // Check every number from 2 up to one less than the input number
            if (number % i == 0) { // If there is no remainder, another number divides it evenly
                isPrime = false; // Mark that it is not a prime number
                break; // Stop checking early because we already found a divisor
            }
        }

        if (isPrime) { // Check the stored boolean result
            System.out.println(number + " is a prime number."); // Print prime confirmation
        } else { // Run if it is not prime
            System.out.println(number + " is not a prime number."); // Print non-prime message
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
