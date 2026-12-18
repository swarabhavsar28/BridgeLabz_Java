package JavaProgrammingElements.Level1;

/*
Problem 13: Write a program to take the perimeter of a square
as user input and calculate the length of its side.

Hint =>
1. Create a Scanner object to take user input.
2. Read the perimeter of the square.
3. Create a variable numberOfSides and assign 4.
4. Calculate the side length by dividing perimeter by numberOfSides.
5. Display the side length and perimeter of the square.

* Author: Swara Bhavsar
* Date: 18.12.2026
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
