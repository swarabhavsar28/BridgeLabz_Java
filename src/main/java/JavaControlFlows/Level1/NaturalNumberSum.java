package JavaControlFlows.Level1;

/*
4. Write a program to check for the natural number and write the sum of n natural numbers 
Hint => 
1. A Natural Number is a positive integer (1,2,3, etc) sometimes with the inclusion of 0
2. A sum of n natural numbers is n * (n+1) / 2 
I/P => number
O/P => If the number is a positive integer then the output is
The sum of ___ natural numbers is ___
Otherwise 
The number ___ is not a natural number

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class NaturalNumberSum {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a number: "); // Ask the user to type a number
        int number = scanner.nextInt(); // Save the whole number entered by the user

        if (number > 0) { // Check if the number is a positive counting number (1, 2, 3, ...)
            int sum = number * (number + 1) / 2; // Calculate the sum from 1 up to that number using the formula
            System.out.println("The sum of " + number + " natural numbers is " + sum); // Display the sum
        } else { // Run this part if the number is zero or negative
            System.out.println("The number " + number + " is not a natural number"); // Tell the user it is not a natural number
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
