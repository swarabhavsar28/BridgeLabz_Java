package JavaProgrammingElements.Level1;

/*
[Swara Bhavsar]: Level 1 questions

Problem Description:
Write a program to take the perimeter of a square as user
input and calculate the length of its side using the formula
Side = Perimeter / 4.

Time Complexity: O(1)
*/

import java.util.Scanner;

// Create SquareSideCalculation class to calculate the side of a square
public class SquareSideCalculation {
    public static void main(String[] args) {

        // Create Scanner object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a double variable perimeter to store user input
        double perimeter;

        // Create an int variable numberOfSides and assign value 4
        int numberOfSides = 4;

        // Take perimeter of the square as user input
        System.out.print("Enter the perimeter of the square: ");
        perimeter = input.nextDouble();

        // Create a double variable side to calculate the length of each side
        double side = perimeter / numberOfSides;

        // Display the side length and perimeter of the square
        System.out.println("The length of the side is " + side +
                           " whose perimeter is " + perimeter);

        // Close the Scanner object
        input.close();
    }
}
