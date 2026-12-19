package JavaControlFlows.Level1;

/*
2. Write a program to check if the first is the smallest of the 3 numbers.
I/P => number1, number2, number3
O/P => Is the first number the smallest? ____

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class SmallestOfThree {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter first number: "); // Ask for the first number
        int number1 = scanner.nextInt(); // Save the first number

        System.out.print("Enter second number: "); // Ask for the second number
        int number2 = scanner.nextInt(); // Save the second number

        System.out.print("Enter third number: "); // Ask for the third number
        int number3 = scanner.nextInt(); // Save the third number

        boolean isFirstSmallest = (number1 <= number2 && number1 <= number3); // Check if the first number is less than or equal to both others

        System.out.println("Is the first number the smallest? " + isFirstSmallest); // Print the result

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
