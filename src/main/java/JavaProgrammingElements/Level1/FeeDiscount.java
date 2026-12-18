package JavaProgrammingElements.Level1;

 /*
[Swara Bhavsar]: Level 1 questions

Problem Description:
Write a program to calculate the discount amount and final
discounted fee for a university course costing INR 125000
with a discount of 10%.

Time Complexity: O(1)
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
