package JavaProgrammingElements.Level1;

/*
Problem 6: Write a program to calculate the discount amount
and final discounted university fee for a course costing
INR 125000 with a discount of 10%.

Hint =>
1. Create variables fee and discountPercent.
2. Calculate discount using (fee * discountPercent) / 100.
3. Calculate discountedFee by subtracting discount from fee.
4. Display the discount amount and final discounted fee.

* Author: Swara Bhavsar
* Date: 18.12.2026
*/

// Create FeeDiscount class to calculate discount and final fee
public class FeeDiscount {
    public static void main(String[] args) {

        // Create a double variable fee and assign value 125000
        double fee = 125000;

        // Create a double variable discountPercent and assign value 10
        double discountPercent = 10;

        // Create a double variable discount to calculate the discount amount
        double discount = (fee * discountPercent) / 100;

        // Create a double variable discountedFee to calculate the final fee
        double discountedFee = fee - discount;

        // Display the discount amount and final discounted fee
        System.out.println("The discount amount is INR " + discount +
                           " and final discounted fee is INR " + discountedFee);
    }
}
