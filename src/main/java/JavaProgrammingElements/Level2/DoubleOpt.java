package JavaProgrammingElements.Level2;

/*
Problem 3: Write a DoubleOpt program to take three
double values a, b and c as user input and perform
four arithmetic operations to understand operator precedence.

Hint =>
1. Create a Scanner object to take user input.
2. Read three double values a, b and c.
3. Calculate result1 using a + b * c.
4. Calculate result2 using a * b + c.
5. If b is not zero, calculate result3 using c + a / b.
6. Calculate result4 using a % b + c.
7. Display the results of all four double operations.

* Author: Swara Bhavsar
* Date: 18.12.2026
*/

import java.util.Scanner;

// Create DoubleOpt class to perform double arithmetic operations
public class DoubleOpt {
    public static void main(String[] args) {

        // Create Scanner object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create double variables a, b and c to store user inputs
        double a, b, c;

        // Take value of a as user input
        System.out.print("Enter the value of a: ");
        a = input.nextDouble();

        // Take value of b as user input
        System.out.print("Enter the value of b: ");
        b = input.nextDouble();

        // Take value of c as user input
        System.out.print("Enter the value of c: ");
        c = input.nextDouble();

        // Create a double variable result1 to calculate a + b * c
        double result1 = a + b * c;

        // Create a double variable result2 to calculate a * b + c
        double result2 = a * b + c;

        // Check if b is not zero before performing division and modulus
        if (b != 0) {

            // Create a double variable result3 to calculate c + a / b
            double result3 = c + a / b;

            // Create a double variable result4 to calculate a % b + c
            double result4 = a % b + c;

            // Display the results of all four double operations
            System.out.println("The results of Double Operations are " +
                               result1 + ", " + result2 + ", " +
                               result3 + ", and " + result4);
        } else {

            // Display results of valid operations
            System.out.println("The results of the first two Double Operations are " +
                               result1 + " and " + result2);

            // Display error message for division and modulus by zero
            System.out.println("Division and modulus by zero are not allowed.");
             }

        // Close the Scanner object
        input.close();
    }
}
