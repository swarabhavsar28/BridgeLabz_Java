package JavaProgrammingElements.Level1;

/*
Problem 10: Write a program to take height in centimeters
as user input and convert it into feet and inches.

Hint =>
1. Create a Scanner object to take user input.
2. Read the height in centimeters.
3. Create variables for conversion factors:
   1 foot = 12 inches and 1 inch = 2.54 centimeters.
4. Calculate heightInInches by dividing height by cmPerInch.
5. Calculate heightInFeet by dividing heightInInches by inchesPerFoot.
6. Display the height in centimeters, feet and inches.

* Author: Swara Bhavsar
* Date: 18.12.2026
*/

import java.util.Scanner;

// Create HeightConversion class to convert height into feet and inches
public class HeightConversion {
    public static void main(String[] args) {

        // Create Scanner object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a double variable height to store height in centimeters
        double height;

        // Create a double variable inchesPerFoot and assign value 12
        double inchesPerFoot = 12;

        // Create a double variable cmPerInch and assign value 2.54
        double cmPerInch = 2.54;

        // Take height in centimeters as user input
        System.out.print("Enter your height in centimeters: ");
        height = input.nextDouble();

        // Create a double variable heightInInches to convert height into inches
        double heightInInches = height / cmPerInch;

        // Create a double variable heightInFeet to convert height into feet
        double heightInFeet = heightInInches / inchesPerFoot;

        // Display height in centimeters, feet and inches
        System.out.println("Your Height in cm is " + height +
                           " while in feet is " + heightInFeet +
                           " and inches is " + heightInInches);

        // Close the Scanner object
        input.close();
    }
}