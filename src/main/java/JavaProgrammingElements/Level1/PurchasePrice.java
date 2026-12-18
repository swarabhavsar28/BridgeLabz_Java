package JavaProgrammingElements.Level1;

/*
Problem 15: Write a program to take the unit price of
an item and the quantity purchased as user input
and calculate the total purchase price.

Hint =>
1. Create a Scanner object to take user input.
2. Read the unit price of the item.
3. Read the quantity of items purchased.
4. Calculate totalPrice by multiplying unitPrice and quantity.
5. Display the total purchase price, quantity and unit price.

* Author: Swara Bhavsar
* Date: 18.12.2026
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