package JavaProgrammingElements.Level1;

/*
Problem 14: Write a program to take distance in feet as user
input and convert it into yards and miles.

Hint =>
1. Create a Scanner object to take user input.
2. Read the distance in feet.
3. Create conversion factors feetPerYard = 3
   and yardsPerMile = 1760.
4. Calculate distanceInYards by dividing distanceInFeet by feetPerYard.
5. Calculate distanceInMiles by dividing distanceInYards by yardsPerMile.
6. Display the distance in feet, yards and miles.

* Author: Swara Bhavsar
* Date: 18.12.2026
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