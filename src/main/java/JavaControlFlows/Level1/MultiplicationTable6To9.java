package JavaControlFlows.Level1;

/*
18. Create a program to find the multiplication table of a number entered by the user from 6 to 9.

Hint =>
a. Take integer input and store it in the variable number
b. Using a for loop, find the multiplication table of number from 6 to 9 and print it in the format number * i = ___

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class MultiplicationTable6To9 {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a number: "); // Ask the user for a whole number
        int number = scanner.nextInt(); // Save the number entered by the user

        for (int i = 6; i <= 9; i++) { // Multiply the number by 6, 7, 8, and 9 one by one
            int result = number * i; // Calculate the product
            System.out.println(number + " * " + i + " = " + result); // Print in the requested format
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
