package JavaProgrammingElements.Level2;

/*
Problem 12: Write a program to take the weight of a person
in pounds as user input and convert it into kilograms
using the approximate conversion factor 1 kilogram = 2.2 pounds.

Hint =>
1. Create a Scanner object to take user input.
2. Read the weight of the person in pounds.
3. Create a variable poundsPerKg and assign 2.2.
4. Calculate weightInKg by dividing weight by poundsPerKg.
5. Display the weight in pounds and kilograms.

* Author: Swara Bhavsar
* Date: 18.12.2026
*/

import java.util.Scanner;

// Create PoundsToKilograms class to convert weight from pounds to kilograms
public class PoundsToKilograms {
    public static void main(String[] args) {

        // Create Scanner object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a double variable weight to store user input in pounds
        double weight;

        // Create a double variable poundsPerKg to store conversion factor
        double poundsPerKg = 2.2;

        // Take weight in pounds as user input
        System.out.print("Enter the weight in pounds: ");
        weight = input.nextDouble();

        // Create a double variable weightInKg to calculate weight in kilograms
        double weightInKg = weight / poundsPerKg;

        // Display the weight in pounds and kilograms
        System.out.println("The weight of the person in pound is " + weight +
                           " and in kg is " + weightInKg);

        // Close the Scanner object
        input.close();
    }
}
