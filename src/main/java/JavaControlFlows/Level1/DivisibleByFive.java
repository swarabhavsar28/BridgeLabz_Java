package JavaControlFlows.Level1;

/*
1. Write a program to check if a number is divisible by 5
I/P => number
O/P => Is the number ___ divisible by 5? ___

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read what the user types

// Main container for the program
public class DivisibleByFive {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a number: "); // Ask the user to type a number
        int number = scanner.nextInt(); // Save the whole number the user typed

        boolean isDivisible = (number % 5 == 0); // Check if dividing by 5 leaves zero remainder

        System.out.println("Is the number " + number + " divisible by 5? " + isDivisible); // Show the final answer

        scanner.close(); // Turn off the keyboard reader to free up memory
    }
}
