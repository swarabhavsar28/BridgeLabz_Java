package JavaProgrammingElements.Level1;

/*
[Swara Bhavsar]: Level 1 questions

Problem Description:
Write a program to create a basic calculator that takes two
floating-point numbers as user input and performs addition,
subtraction, multiplication, and division.

Time Complexity: O(1)
*/

import java.util.Scanner;

// Create BasicCalculator class to perform arithmetic operations
public class BasicCalculator {
    public static void main(String[] args) {

        // Create Scanner object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create double variables number1 and number2 to store user inputs
        double number1, number2;

        // Take first number as user input
        System.out.print("Enter the first number: ");
        number1 = input.nextDouble();

        // Take second number as user input
        System.out.print("Enter the second number: ");
        number2 = input.nextDouble();

        // Create a double variable addition to calculate the sum
        double addition = number1 + number2;

        // Create a double variable subtraction to calculate the difference
        double subtraction = number1 - number2;

        // Create a double variable multiplication to calculate the product
        double multiplication = number1 * number2;

        // Create a double variable division to calculate the quotient
        double division = number1 / number2;

        // Display the results of all arithmetic operations
        System.out.println("The addition, subtraction, multiplication and division value of 2 numbers "
                           + number1 + " and " + number2 + " is "
                           + addition + ", " + subtraction + ", "
                           + multiplication + ", and " + division);

        // Close the Scanner object
        input.close();
    }
}

