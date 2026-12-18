package JavaProgrammingElements.Level1;

/*
[Swara Bhavsar]: Level 1 questions

Problem Description:
Write a program to convert a distance of 10.8 kilometers
into miles using the given conversion factor.

Time Complexity: O(1)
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
