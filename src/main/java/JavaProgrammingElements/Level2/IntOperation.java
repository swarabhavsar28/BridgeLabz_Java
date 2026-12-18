package JavaProgrammingElements.Level2;

/*
Problem 2: Write an IntOperation program to take three
integer values a, b and c as user input and perform
four arithmetic operations to understand operator precedence.

Hint =>
1. Create a Scanner object to take user input.
2. Read three integer values a, b and c.
3. Calculate result1 using a + b * c.
4. Calculate result2 using a * b + c.
5. If b is not zero, calculate result3 using c + a / b.
6. Calculate result4 using a % b + c.
7. Display the results of the integer operations.

* Author: Swara Bhavsar
* Date: 18.12.2026
*/

import java.util.Scanner;

// Create IntOperation class to perform integer arithmetic operations
public class IntOperation {
    public static void main(String[] args) {

        // Create Scanner object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create int variables a, b and c to store user inputs
        int a, b, c;

        // Take value of a as user input
        System.out.print("Enter the value of a: ");
        a = input.nextInt();

        // Take value of b as user input
        System.out.print("Enter the value of b: ");
        b = input.nextInt();

        // Take value of c as user input
        System.out.print("Enter the value of c: ");
        c = input.nextInt();

        // Create an int variable result1 to calculate a + b * c
        int result1 = a + b * c;

        // Create an int variable result2 to calculate a * b + c
        int result2 = a * b + c;

        // Check if b is not zero before performing division and modulus
        if (b != 0) {

            // Create an int variable result3 to calculate c + a / b
            int result3 = c + a / b;

            // Create an int variable result4 to calculate a % b + c
            int result4 = a % b + c;

            // Display the results of all four integer operations
            System.out.println("The results of Int Operations are " +
                               result1 + ", " + result2 + ", " +
                               result3 + ", and " + result4);
        } else {

            // Display results of valid operations
            System.out.println("The results of the first two Int Operations are " +
                               result1 + " and " + result2);

            // Display error message for division and modulus by zero
            System.out.println("Division and modulus by zero are not allowed.");
        }

        // Close the Scanner object
        input.close();
    }
}
