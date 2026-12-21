package JavaMethods.Level1;

/*
5. Write a program to check whether a number is positive, negative, or zero.

Hint => Get integer input from the user. Write a Method to return -1 for negative number, 1
for positive number and 0 if number is zero

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class CheckNumberSign {
    // Method to classify an integer: -1 for negative, 1 for positive, 0 for zero
    public static int checkNumberSign(int number) {
        if (number < 0) { // Check if the number is negative
            return -1; // Return -1 for negative numbers
        } else if (number > 0) { // Check if the number is positive
            return 1; // Return 1 for positive numbers
        } else { // Handle zero
            return 0; // Return 0 when the number is zero
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter an integer: "); // Prompt the user for an integer
        int number = scanner.nextInt(); // Store the user's input

        int sign = checkNumberSign(number); // Call the method to get the sign indicator

        if (sign == 1) { // Positive result
            System.out.println(number + " is positive."); // Print positive message
        } else if (sign == -1) { // Negative result
            System.out.println(number + " is negative."); // Print negative message
        } else { // Zero result
            System.out.println(number + " is zero."); // Print zero message
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}