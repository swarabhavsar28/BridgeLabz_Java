package JavaProgrammingElements.Level2;

/*
Problem 11: Write a program to take Principal, Rate of Interest
and Time as user input and calculate Simple Interest using
the formula Simple Interest = (Principal * Rate * Time) / 100.

Hint =>
1. Create a Scanner object to take user input.
2. Read the principal amount.
3. Read the annual rate of interest.
4. Read the time period in years.
5. Create a variable percentageFactor and assign 100.
6. Calculate simpleInterest using
   (principal * rate * time) / percentageFactor.
7. Display the simple interest, principal, rate and time.

* Author: Swara Bhavsar
* Date: 18.12.2026
*/

import java.util.Scanner;

// Create SimpleInterest class to calculate simple interest
public class SimpleInterest {
    public static void main(String[] args) {

        // Create Scanner object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create double variables principal, rate and time to store user inputs
        double principal, rate, time;

        // Create a double variable percentageFactor and assign value 100
        double percentageFactor = 100.0;

        // Take principal amount as user input
        System.out.print("Enter the principal amount: ");
        principal = input.nextDouble();

        // Take rate of interest as user input
        System.out.print("Enter the rate of interest: ");
        rate = input.nextDouble();

        // Take time in years as user input
        System.out.print("Enter the time in years: ");
        time = input.nextDouble();

        // Create a double variable simpleInterest to calculate simple interest
        double simpleInterest = (principal * rate * time) / percentageFactor;

        // Display the simple interest, principal, rate and time
        System.out.println("The Simple Interest is " + simpleInterest +
                           " for Principal " + principal +
                           ", Rate of Interest " + rate +
                           " and Time " + time + ".");

        // Close the Scanner object
        input.close();
    }
}
