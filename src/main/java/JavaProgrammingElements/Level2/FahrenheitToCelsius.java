package JavaProgrammingElements.Level2;

/*
Problem 5: Write a program to take temperature in Fahrenheit
as user input and convert it into Celsius using
the formula Celsius = (Fahrenheit - 32) * 5/9.

Hint =>
1. Create a Scanner object to take user input.
2. Read the temperature in Fahrenheit.
3. Create variables to store the conversion constants
   fahrenheitOffset = 32.0, numerator = 5.0 and denominator = 9.0.
4. Calculate celsiusResult using the Fahrenheit to Celsius formula.
5. Display the temperature in Fahrenheit and Celsius.

* Author: Swara Bhavsar
* Date: 18.12.2026
*/

import java.util.Scanner;

// Create FahrenheitToCelsius class to convert Fahrenheit into Celsius
public class FahrenheitToCelsius {
    public static void main(String[] args) {

        // Create Scanner object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a double variable fahrenheit to store user input
        double fahrenheit;

        // Create double variables to store temperature conversion constants
        double fahrenheitOffset = 32.0;
        double numerator = 5.0;
        double denominator = 9.0;

        // Take temperature in Fahrenheit as user input
        System.out.print("Enter the temperature in Fahrenheit: ");
        fahrenheit = input.nextDouble();

        // Create a double variable celsiusResult to calculate temperature in Celsius
        double celsiusResult = (fahrenheit - fahrenheitOffset) * numerator / denominator;

        // Display the converted temperature in Celsius
        System.out.println("The " + fahrenheit + " fahrenheit is " +
                           celsiusResult + " celsius");

        // Close the Scanner object
        input.close();
    }
}
