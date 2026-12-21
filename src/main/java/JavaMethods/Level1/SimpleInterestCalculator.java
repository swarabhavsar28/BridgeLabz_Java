package JavaMethods.Level1;

/*
1. Write a program to input the Principal, Rate, and Time values and calculate Simple Interest.

Hint =>
a. Simple Interest = Principal * Rate * Time / 100
b. Take user input for principal, rate, time
c. Write a method to calculate the simple interest given principle, rate and time as parameters
d. Output “The Simple Interest is ___ for Principal ___, Rate of Interest ___ and Time ___”

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class SimpleInterestCalculator {
    // Method to compute simple interest from principal, rate, and time
    public static double calculateSimpleInterest(double principal, double rate, double time) {
        return (principal * rate * time) / 100.0; // Apply the simple interest formula
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter Principal: "); // Prompt for principal amount
        double principal = scanner.nextDouble(); // Store principal

        System.out.print("Enter Rate of Interest: "); // Prompt for annual interest rate
        double rate = scanner.nextDouble(); // Store rate

        System.out.print("Enter Time: "); // Prompt for time period
        double time = scanner.nextDouble(); // Store time

        double simpleInterest = calculateSimpleInterest(principal, rate, time); // Compute simple interest via helper method

        System.out.println("The Simple Interest is " + simpleInterest
                + " for Principal " + principal
                + ", Rate of Interest " + rate
                + " and Time " + time); // Print formatted result

        scanner.close(); // Close the keyboard reader to free up memory
    }
}