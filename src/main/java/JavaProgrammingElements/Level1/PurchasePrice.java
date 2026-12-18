package JavaProgrammingElements.Level1;

/*
[Swara Bhavsar]: Level 1 questions

Problem Description:
Write a program to take the unit price of an item and
the quantity to be purchased as user input and calculate
the total purchase price.

Time Complexity: O(1)
*/

import java.util.Scanner;

// Create PurchasePriceCalculation class to calculate the total purchase price
public class PurchasePrice {
    public static void main(String[] args) {

        // Create Scanner object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a double variable unitPrice to store the price of one item
        double unitPrice;

        // Create an int variable quantity to store the number of items
        int quantity;

        // Take unit price of the item as user input
        System.out.print("Enter the unit price of the item: ");
        unitPrice = input.nextDouble();

        // Take quantity of items as user input
        System.out.print("Enter the quantity of items: ");
        quantity = input.nextInt();

        // Create a double variable totalPrice to calculate the total purchase price
        double totalPrice = unitPrice * quantity;

        // Display the total purchase price, quantity and unit price
        System.out.println("The total purchase price is INR " + totalPrice +
                           " if the quantity " + quantity +
                           " and unit price is INR " + unitPrice);

        // Close the Scanner object
        input.close();
    }
}