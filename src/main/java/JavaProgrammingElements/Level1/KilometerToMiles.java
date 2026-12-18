package JavaProgrammingElements.Level1;

/*
[Swara Bhavsar]: Level 1 questions

Problem Description:
Write a program to take distance in kilometers as user input
and convert it into miles using the conversion formula
1 mile = 1.6 kilometers.

Time Complexity: O(1)
*/

import java.util.Scanner;

// Create KilometerToMiles class to convert kilometers into miles
public class KilometerToMiles {
    public static void main(String[] args) {

        // Create Scanner object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a double variable km to store distance in kilometers
        double km;

        // Create a double variable kmPerMile to store conversion factor
        double kmPerMile = 1.6;

        // Take distance in kilometers as user input
        System.out.print("Enter the distance in kilometers: ");
        km = input.nextDouble();

        // Create a double variable miles to calculate distance in miles
        double miles = km / kmPerMile;

        // Display the converted distance in miles
        System.out.println("The total miles is " + miles +
                           " mile for the given " + km + " km");

        // Close the Scanner object
        input.close();
    }
}
