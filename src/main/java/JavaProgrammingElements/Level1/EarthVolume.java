package JavaProgrammingElements.Level1;

/*
[Swara Bhavsar]: Level 1 questions

Problem Description:
Write a program to calculate the volume of Earth in cubic
kilometers and cubic miles using the formula for the
volume of a sphere and Earth's radius of 6378 km.

Time Complexity: O(1)
*/

// Create EarthVolume class to calculate the volume of Earth
public class EarthVolume {
    public static void main(String[] args) {

        // Create a double variable radiusKm and assign value 6378
        double radiusKm = 6378;

        // Create a double variable pi to store the value of pi
        double pi = Math.PI;

        // Create a double variable kmPerMile to store the conversion factor
        double kmPerMile = 1.6;

        // Create a double variable radiusMiles to convert radius into miles
        double radiusMiles = radiusKm / kmPerMile;

        // Create a double variable volumeKm to calculate volume in cubic kilometers
        double volumeKm = (4.0 / 3.0) * pi * radiusKm * radiusKm * radiusKm;

        // Create a double variable volumeMiles to calculate volume in cubic miles
        double volumeMiles = (4.0 / 3.0) * pi * radiusMiles * radiusMiles * radiusMiles;

        // Display the volume of Earth in cubic kilometers and cubic miles
        System.out.println("The volume of earth in cubic kilometers is " +
                           volumeKm + " and cubic miles is " + volumeMiles);
    }
}
