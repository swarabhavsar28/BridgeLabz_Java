package JavaProgrammingElements.Level2;

/*
Problem 9: Write a program to take the three sides of
a triangular park as user input and calculate the number
of rounds an athlete must run to complete a 5 km distance.

Hint =>
1. Create a Scanner object to take user input.
2. Read the three sides of the triangular park in meters.
3. Create variables targetDistanceKm = 5 and metersPerKm = 1000.
4. Calculate the perimeter by adding all three sides.
5. Convert the target distance from kilometers into meters.
6. Check whether the given sides form a valid triangle.
7. Calculate rounds by dividing targetDistanceMeters by perimeter.
8. Display the number of rounds required to complete 5 km.

* Author: Swara Bhavsar
* Date: 18.12.2026
*/

import java.util.Scanner;

// Create AthleteRounds class to calculate the number of rounds
public class AthleteRounds {
    public static void main(String[] args) {

        // Create Scanner object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create double variables side1, side2 and side3 to store user inputs
        double side1, side2, side3;

        // Create a double variable targetDistanceKm and assign value 5
        double targetDistanceKm = 5;

        // Create a double variable metersPerKm to store conversion factor
        double metersPerKm = 1000;

        // Take first side of the triangular park as user input
        System.out.print("Enter the first side of the park in meters: ");
        side1 = input.nextDouble();

        // Take second side of the triangular park as user input
        System.out.print("Enter the second side of the park in meters: ");
        side2 = input.nextDouble();

        // Take third side of the triangular park as user input
        System.out.print("Enter the third side of the park in meters: ");
        side3 = input.nextDouble();

        // Create a double variable perimeter to calculate park perimeter
        double perimeter = side1 + side2 + side3;

        // Create a double variable targetDistanceMeters to convert km into meters
        double targetDistanceMeters = targetDistanceKm * metersPerKm;

        // Check if the three sides form a valid triangle
        if (side1 > 0 && side2 > 0 && side3 > 0 &&
            side1 + side2 > side3 &&
            side2 + side3 > side1 &&
            side1 + side3 > side2) {

            // Create a double variable rounds to calculate number of rounds
            double rounds = targetDistanceMeters / perimeter;

            // Display the number of rounds required
            System.out.println("The total number of rounds the athlete will run is " +
                               rounds + " to complete " + targetDistanceKm + " km");
        } else {

            // Display error message for invalid triangle sides
            System.out.println("Invalid triangle sides.");
        }

        // Close the Scanner object
        input.close();
    }
}


