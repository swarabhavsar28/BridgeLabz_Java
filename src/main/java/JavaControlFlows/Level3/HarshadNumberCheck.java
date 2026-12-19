package JavaControlFlows.Level3;

/*
3. Check whether a user-entered integer is a Harshad Number (divisible by the sum of its digits).

Hint =>
a. Example: 21 is divisible by 2 + 1 = 3.
b. Read an integer into 'number'.
c. Initialize 'sum' to 0.
d. Use a while loop to visit each digit.
e. Add each digit to 'sum'.
f. Check if 'number' is divisible by 'sum'.
g. Print Harshad Number or Not a Harshad Number.

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class HarshadNumberCheck {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter an integer: "); // Ask the user for a whole number
        int number = scanner.nextInt(); // Store the user's input

        int sum = 0; // Store the sum of all digits
        int temp = Math.abs(number); // Make a positive copy so we can inspect each digit without losing 'number'

        while (temp != 0) { // Repeat until every digit has been processed
            int digit = temp % 10; // Grab the last digit
            sum += digit; // Add that digit to the running sum
            temp = temp / 10; // Remove the last digit
        }

        if (sum != 0 && number % sum == 0) { // Avoid dividing by zero, then check if 'number' divides evenly by 'sum'
            System.out.println(number + " is a Harshad Number."); // Confirm it is a Harshad Number
        } else { // Run if it is not divisible by the digit sum
            System.out.println(number + " is Not a Harshad Number."); // State that it is not a Harshad Number
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
