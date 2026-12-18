package JavaProgrammingElements.Level1;

/*
Problem 4: Write a program to calculate the profit and
profit percentage using a cost price of INR 129
and a selling price of INR 191.

Hint =>
1. Create variables costPrice and sellingPrice.
2. Calculate profit by subtracting costPrice from sellingPrice.
3. Calculate profitPercentage using (profit / costPrice) * 100.
4. Display the cost price, selling price, profit and
   profit percentage using a single print statement.

* Author: Swara Bhavsar
* Date: 18.12.2026
*/

// Create ProfitCalculation class to calculate profit and profit percentage
public class ProfitCalculation {
    public static void main(String[] args) {

        // Create a double variable costPrice and assign value 129
        double costPrice = 129;

        // Create a double variable sellingPrice and assign value 191
        double sellingPrice = 191;

        // Create a double variable profit to calculate the profit
        double profit = sellingPrice - costPrice;

        // Create a double variable profitPercentage to calculate profit percentage
        double profitPercentage = (profit / costPrice) * 100;

        // Display the cost price, selling price, profit and profit percentage
        // using a single print statement
        System.out.println("The Cost Price is INR " + costPrice +
                           " and Selling Price is INR " + sellingPrice +
                           "\nThe Profit is INR " + profit +
                           " and the Profit Percentage is " + profitPercentage + "%");
    }
}