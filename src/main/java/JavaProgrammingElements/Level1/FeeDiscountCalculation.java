package JavaProgrammingElements.Level1;

/*
Problem 9: Write a program to take the university course fee
and discount percentage as user input and calculate
the discount amount and final discounted fee.

Hint =>
1. Create a Scanner object to take user input.
2. Read the course fee and discount percentage from the user.
3. Calculate discount using (fee * discountPercent) / 100.
4. Calculate discountedFee by subtracting discount from fee.
5. Display the discount amount and final discounted fee.

* Author: Swara Bhavsar
* Date: 18.12.2026
*/

import java.util.Scanner;

// Create FeeDiscountCalculation class to calculate discount and final fee
public class FeeDiscountCalculation {
    public static void main(String[] args) {

        // Create Scanner object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a double variable fee to store the course fee
        double fee;

        // Create a double variable discountPercent to store discount percentage
        double discountPercent;

        // Take the course fee as user input
        System.out.print("Enter the course fee: ");
        fee = input.nextDouble();

        // Take the discount percentage as user input
        System.out.print("Enter the discount percentage: ");
        discountPercent = input.nextDouble();

        // Create a double variable discount to calculate the discount amount
        double discount = (fee * discountPercent) / 100;

        // Create a double variable discountedFee to calculate the final fee
        double discountedFee = fee - discount;

        // Display the discount amount and final discounted fee
        System.out.println("The discount amount is INR " + discount +
                           " and final discounted fee is INR " + discountedFee);

        // Close the Scanner object
        input.close();
    }
}
