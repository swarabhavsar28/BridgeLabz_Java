package JavaProgrammingElements.Level2;

/*
Problem 7: Write a program to take two numbers as user input
and swap their values using a temporary variable.

Hint =>
1. Create a Scanner object to take user input.
2. Read two integer values number1 and number2.
3. Create a temporary variable temp and assign number1 to it.
4. Assign the value of number2 to number1.
5. Assign the value of temp to number2.
6. Display the swapped values of number1 and number2.

* Author: Swara Bhavsar
* Date: 18.12.2026
*/

import java.util.Scanner;

// Create SwapNumbers class to swap two numbers
public class SwapNumbers {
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

        // Create a temporary variable to store the value of number1
        int temp = number1;

        // Assign the value of number2 to number1
        number1 = number2;

        // Assign the original value of number1 to number2
        number2 = temp;

        // Display the swapped numbers
        System.out.println("The swapped numbers are " + number1 +
                           " and " + number2);

        // Close the Scanner object
        input.close();
    }
}
