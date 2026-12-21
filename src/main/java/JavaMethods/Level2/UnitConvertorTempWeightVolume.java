package JavaMethods.Level2;

/*
6. Extend or Create a UnitConvertor utility class with static methods to convert:
   - Fahrenheit to Celsius
   - Celsius to Fahrenheit
   - Pounds to kilograms (pounds2kilograms = 0.453592)
   - Kilograms to pounds (kilograms2pounds = 2.20462)
   - Gallons to liters (gallons2liters = 3.78541)
   - Liters to gallons (liters2gallons = 0.264172)

* Author: Swara Bhavsar
* Date: 21-12-2026
*/

import java.util.Scanner; // Bring in the Scanner tool to read keyboard input

// Utility class containing static temperature, weight, and volume conversion methods
class UnitConvertorExtended {
    // Convert Fahrenheit to Celsius
    public static double convertFarhenheitToCelsius(double farhenheit) {
        double farhenheit2celsius = (farhenheit - 32) * 5 / 9; // Apply F -> C formula
        return farhenheit2celsius; // Return converted temperature
    }

    // Convert Celsius to Fahrenheit
    public static double convertCelsiusToFarhenheit(double celsius) {
        double celsius2farhenheit = (celsius * 9 / 5) + 32; // Apply C -> F formula
        return celsius2farhenheit; // Return converted temperature
    }

    // Convert pounds to kilograms
    public static double convertPoundsToKilograms(double pounds) {
        double pounds2kilograms = 0.453592; // Conversion factor from lb to kg
        return pounds * pounds2kilograms; // Return converted weight
    }

    // Convert kilograms to pounds
    public static double convertKilogramsToPounds(double kilograms) {
        double kilograms2pounds = 2.20462; // Conversion factor from kg to lb
        return kilograms * kilograms2pounds; // Return converted weight
    }

    // Convert gallons to liters
    public static double convertGallonsToLiters(double gallons) {
        double gallons2liters = 3.78541; // Conversion factor from gal to L
        return gallons * gallons2liters; // Return converted volume
    }

    // Convert liters to gallons
    public static double convertLitersToGallons(double liters) {
        double liters2gallons = 0.264172; // Conversion factor from L to gal
        return liters * liters2gallons; // Return converted volume
    }
}

// Main container to test and demonstrate the UnitConvertorExtended utility class
public class UnitConvertorTempWeightVolume {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter temperature in Fahrenheit: "); // Prompt for Fahrenheit
        double fahrenheit = scanner.nextDouble(); // Read Fahrenheit
        System.out.printf("%.2f F = %.6f C%n", fahrenheit, UnitConvertorExtended.convertFarhenheitToCelsius(fahrenheit)); // Display F -> C

        System.out.print("Enter temperature in Celsius: "); // Prompt for Celsius
        double celsius = scanner.nextDouble(); // Read Celsius
        System.out.printf("%.2f C = %.6f F%n", celsius, UnitConvertorExtended.convertCelsiusToFarhenheit(celsius)); // Display C -> F

        System.out.print("Enter weight in pounds: "); // Prompt for pounds
        double pounds = scanner.nextDouble(); // Read pounds
        System.out.printf("%.2f lb = %.6f kg%n", pounds, UnitConvertorExtended.convertPoundsToKilograms(pounds)); // Display lb -> kg

        System.out.print("Enter weight in kilograms: "); // Prompt for kilograms
        double kilograms = scanner.nextDouble(); // Read kilograms
        System.out.printf("%.2f kg = %.6f lb%n", kilograms, UnitConvertorExtended.convertKilogramsToPounds(kilograms)); // Display kg -> lb

        System.out.print("Enter volume in gallons: "); // Prompt for gallons
        double gallons = scanner.nextDouble(); // Read gallons
        System.out.printf("%.2f gal = %.6f L%n", gallons, UnitConvertorExtended.convertGallonsToLiters(gallons)); // Display gal -> L

        System.out.print("Enter volume in liters: "); // Prompt for liters
        double liters = scanner.nextDouble(); // Read liters
        System.out.printf("%.2f L = %.6f gal%n", liters, UnitConvertorExtended.convertLitersToGallons(liters)); // Display L -> gal

        scanner.close(); // Close Scanner to free memory
    }
}
