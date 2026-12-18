package JavaProgrammingElements.Level2;

/*
Problem 1: Write a program to take two numbers as user input
and calculate their quotient and remainder.

Hint =>
1. Create a Scanner object to take user input.
2. Read two integer values number1 and number2.
3. Check that number2 is not zero.
4. Calculate quotient using the division operator (/).
5. Calculate remainder using the modulus operator (%).
6. Display the quotient and remainder.

* Author: Swara Bhavsar
* Date: 18.12.2026
*/

import java.util.Scanner;

// Create QuotientRemainder class to calculate quotient and remainder
public class QuotientRemainder {
    public static void main(String[] args) {

        // Create Scanner object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create int variables number1 and number2 to store user inputs
        int number1, number2;

        // Take first number as user input
        System.out.print("Enter the first number: ");
        number1 = input.nextInt();

        // Take second number as user input
        System.out.print("Enter the second number: ");
        number2 = input.nextInt();

        // Check if the divisor is not zero
        if (number2 != 0) {

            // Create an int variable quotient to calculate the quotient
            int quotient = number1 / number2;

            // Create an int variable remainder to calculate the remainder
            int remainder = number1 % number2;

            // Display the quotient and remainder
            System.out.println("The Quotient is " + quotient +
                               " and Remainder is " + remainder +
                               " of two numbers " + number1 + " and " + number2);
        } else {

            // Display error message when divisor is zero
            System.out.println("Division by zero is not allowed.");
        }

        // Close the Scanner object
        input.close();
    }
}