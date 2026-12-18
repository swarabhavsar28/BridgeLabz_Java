package JavaProgrammingElements.Level1;

/*
Problem 12: Write a program to take the base and height
of a triangle as user input and calculate its area
in square centimeters and square inches.

Hint =>
1. Create a Scanner object to take user input.
2. Read the base and height of the triangle in centimeters.
3. Calculate areaInCm using the formula 0.5 * base * height.
4. Convert areaInCm into square inches by dividing it
   by (cmPerInch * cmPerInch).
5. Display the area in square centimeters and square inches.

* Author: Swara Bhavsar
* Date: 18.12.2026
*/

import java.util.Scanner;

// Create TriangleArea class to calculate the area of a triangle
public class TriangleArea {
    public static void main(String[] args) {

        // Create Scanner object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create double variables base and height to store user inputs
        double base, height;

        // Create a double variable cmPerInch to store conversion factor
        double cmPerInch = 2.54;

        // Create a double variable areaFactor to store the triangle area factor
        double areaFactor = 0.5;

        // Take base of the triangle as user input
        System.out.print("Enter the base of the triangle in cm: ");
        base = input.nextDouble();

        // Take height of the triangle as user input
        System.out.print("Enter the height of the triangle in cm: ");
        height = input.nextDouble();

        // Create a double variable areaInCm to calculate area in square centimeters
        double areaInCm = areaFactor * base * height;

        // Create a double variable areaInInches to calculate area in square inches
        double areaInInches = areaInCm / (cmPerInch * cmPerInch);

        // Display the area of the triangle in square centimeters and square inches
        System.out.println("The area of triangle in square centimeters is " +
                           areaInCm + " and square inches is " + areaInInches);

        // Close the Scanner object
        input.close();
    }
}
