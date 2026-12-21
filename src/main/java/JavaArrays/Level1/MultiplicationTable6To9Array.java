package JavaArrays.Level1;

/*
5. Create a program to find the multiplication table of a number entered by the user from 6 to 9 and display the result

Hint =>
a. Take integer input and store it in the variable number as well as define an integer array to store the multiplication result in the variable multiplicationResult
b. Using a for loop, find the multiplication table of numbers from 6 to 9 and save the result in the array
c. Finally, display the result from the array in the format number * i = ___

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class MultiplicationTable6To9Array {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a number: "); // Ask the user for a whole number
        int number = scanner.nextInt(); // Store the user's input in 'number'

        int[] multiplicationResult = new int[4]; // Allocate space for results of multiplying by 6, 7, 8, and 9

        for (int i = 6; i <= 9; i++) { // Compute products for multipliers 6 through 9
            multiplicationResult[i - 6] = number * i; // Save the product at zero-based index i - 6
        }

        for (int i = 6; i <= 9; i++) { // Display every saved product in order
            System.out.println(number + " * " + i + " = " + multiplicationResult[i - 6]); // Print in the requested format
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}