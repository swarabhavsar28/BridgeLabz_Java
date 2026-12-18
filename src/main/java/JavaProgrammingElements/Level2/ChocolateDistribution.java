package JavaProgrammingElements.Level2;

/*
Problem 10: Write a program to distribute N chocolates
equally among M children and calculate the number of
chocolates each child receives and the remaining chocolates.

Hint =>
1. Create a Scanner object to take user input.
2. Read numberOfChocolates and numberOfChildren.
3. Check that chocolates are non-negative and children are positive.
4. Calculate chocolatesPerChild using the division operator (/).
5. Calculate remainingChocolates using the modulus operator (%).
6. Display the chocolates received per child and remaining chocolates.

* Author: Swara Bhavsar
* Date: 18.12.2026
*/

import java.util.Scanner;

// Create ChocolateDistribution class to distribute chocolates among children
public class ChocolateDistribution {
    public static void main(String[] args) {

        // Create Scanner object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create int variables to store user inputs
        int numberOfChocolates, numberOfChildren;

        // Take number of chocolates as user input
        System.out.print("Enter the number of chocolates: ");
        numberOfChocolates = input.nextInt();

        // Take number of children as user input
        System.out.print("Enter the number of children: ");
        numberOfChildren = input.nextInt();

        // Check if the number of chocolates is non-negative and children is positive
        if (numberOfChocolates >= 0 && numberOfChildren > 0) {

            // Create an int variable chocolatesPerChild to calculate equal distribution
            int chocolatesPerChild = numberOfChocolates / numberOfChildren;

            // Create an int variable remainingChocolates to calculate remaining chocolates
            int remainingChocolates = numberOfChocolates % numberOfChildren;

            // Display the chocolates per child and remaining chocolates
            System.out.println("The number of chocolates each child gets is " +
                               chocolatesPerChild +
                               " and the number of remaining chocolates are " +
                               remainingChocolates);
        } else {

            // Display error message for invalid input
            System.out.println("Enter a non-negative number of chocolates and a positive number of children.");
        }

        // Close the Scanner object
        input.close();
    }
}
