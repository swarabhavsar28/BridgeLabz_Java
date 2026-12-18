package JavaProgrammingElements.Level1;

/*
[Swara Bhavsar]: Level 1 questions

Problem Description:
Write a program to take distance in feet as user input
and convert it into yards and miles using the conversion
factors 1 yard = 3 feet and 1 mile = 1760 yards.

Time Complexity: O(1)
*/

import java.util.Scanner;

// Create DistanceConversion class to convert feet into yards and miles
public class FeetToYardsAndMiles {
    public static void main(String[] args) {

        // Create Scanner object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a double variable distanceInFeet to store user input
        double distanceInFeet;

        // Create a double variable feetPerYard and assign value 3
        double feetPerYard = 3;

        // Create a double variable yardsPerMile and assign value 1760
        double yardsPerMile = 1760;

        // Take distance in feet as user input
        System.out.print("Enter the distance in feet: ");
        distanceInFeet = input.nextDouble();

        // Create a double variable distanceInYards to convert feet into yards
        double distanceInYards = distanceInFeet / feetPerYard;

        // Create a double variable distanceInMiles to convert yards into miles
        double distanceInMiles = distanceInYards / yardsPerMile;

        // Display the distance in feet, yards and miles
        System.out.println("The distance in feet is " + distanceInFeet +
                           " while in yards is " + distanceInYards +
                           " and miles is " + distanceInMiles);

        // Close the Scanner object
        input.close();
    }
}