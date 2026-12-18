package JavaProgrammingElements.Level2;

/*
Problem 4: Write a program to take temperature in Celsius
as user input and convert it into Fahrenheit using
the formula Fahrenheit = (Celsius * 9/5) + 32.

Hint =>
1. Create a Scanner object to take user input.
2. Read the temperature in Celsius.
3. Create variables to store the conversion constants
   numerator = 9.0, denominator = 5.0 and fahrenheitOffset = 32.0.
4. Calculate fahrenheitResult using the Celsius to Fahrenheit formula.
5. Display the temperature in Celsius and Fahrenheit.

* Author: Swara Bhavsar
* Date: 18.12.2026
*/

import java.util.Scanner;

// Create TemperaturConversion class to convert Celsius into Fahrenheit
public class CelciusToFahrenheit {
    public static void main(String[] args) {

        // Create Scanner object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a double variable celsius to store user input
        double celsius;

        // Create double variables to store temperature conversion constants
        double numerator = 9.0;
        double denominator = 5.0;
        double fahrenheitOffset = 32.0;

        // Take temperature in Celsius as user input
        System.out.print("Enter the temperature in Celsius: ");
        celsius = input.nextDouble();

        // Create a double variable fahrenheitResult to calculate temperature in Fahrenheit
        double fahrenheitResult = (celsius * numerator / denominator) + fahrenheitOffset;

        // Display the converted temperature in Fahrenheit
        System.out.println("The " + celsius + " celsius is " +
                           fahrenheitResult + " fahrenheit");

        // Close the Scanner object
        input.close();
    }
}
