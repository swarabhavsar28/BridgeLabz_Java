package JavaProgrammingElements.Level1;

/*
Problem 3: Write a program to convert a distance of
10.8 kilometers into miles.

Hint =>
1. Create a variable distanceInKm and assign 10.8.
2. Create a variable to store the conversion factor.
3. Calculate the distance in miles using the given factor.
4. Display the distance in kilometers and miles.

* Author: Swara Bhavsar
* Date: 18.12.2026
*/

// Create DistanceConversion class to convert kilometers into miles
public class KmToMilesConversion {
    public static void main(String[] args) {

        // Create a double variable distanceInKm and assign value 10.8
        double distanceInKm = 10.8;

        // Create a double variable milesPerKm to store the conversion factor
        double milesPerKm = 1.6;

        // Create a double variable distanceInMiles to calculate distance in miles
        double distanceInMiles = distanceInKm * milesPerKm;

        // Display the converted distance in miles
        System.out.println("The distance " + distanceInKm +
                           " km in miles is " + distanceInMiles);
    }
}
