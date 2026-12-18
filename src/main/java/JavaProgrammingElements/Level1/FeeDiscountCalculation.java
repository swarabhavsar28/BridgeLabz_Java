package JavaProgrammingElements.Level1;

/*
[Swara Bhavsar]: Level 1 questions

Problem Description:
Write a program to take the student's course fee and university
discount percentage as user input and calculate the discount
amount and final discounted fee.

Time Complexity: O(1)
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
