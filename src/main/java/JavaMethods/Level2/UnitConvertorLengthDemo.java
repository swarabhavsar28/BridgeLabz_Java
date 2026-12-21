package JavaMethods.Level2;

/*
5. Extend or Create a UnitConvertor utility class with static methods to convert:
   - Yards to feet (yards2feet = 3)
   - Feet to yards (feet2yards = 0.333333)
   - Meters to inches (meters2inches = 39.3701)
   - Inches to meters (inches2meters = 0.0254)
   - Inches to centimeters (inches2cm = 2.54)

* Author: Swara Bhavsar
* Date: 21-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool to read keyboard input

// Utility class containing static length and imperial-to-metric conversion methods
class UnitConvertorLength {
    // Convert yards to feet
    public static double convertYardsToFeet(double yards) {
        double yards2feet = 3; // Conversion factor from yards to feet
        return yards * yards2feet; // Return converted length
    }

    // Convert feet to yards
    public static double convertFeetToYards(double feet) {
        double feet2yards = 0.333333; // Conversion factor from feet to yards
        return feet * feet2yards; // Return converted length
    }

    // Convert meters to inches
    public static double convertMetersToInches(double meters) {
        double meters2inches = 39.3701; // Conversion factor from meters to inches
        return meters * meters2inches; // Return converted length
    }

    // Convert inches to meters
    public static double convertInchesToMeters(double inches) {
        double inches2meters = 0.0254; // Conversion factor from inches to meters
        return inches * inches2meters; // Return converted length
    }

    // Convert inches to centimeters
    public static double convertInchesToCentimeters(double inches) {
        double inches2cm = 2.54; // Conversion factor from inches to centimeters
        return inches * inches2cm; // Return converted length
    }
}

// Main container to test and demonstrate the UnitConvertorLength utility class
public class UnitConvertorLengthDemo {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter length in yards: "); // Prompt for yards
        double yards = scanner.nextDouble(); // Read yards
        System.out.printf("%.2f yd = %.6f ft%n", yards, UnitConvertorLength.convertYardsToFeet(yards)); // Display yd -> ft

        System.out.print("Enter length in feet: "); // Prompt for feet
        double feet = scanner.nextDouble(); // Read feet
        System.out.printf("%.2f ft = %.6f yd%n", feet, UnitConvertorLength.convertFeetToYards(feet)); // Display ft -> yd

        System.out.print("Enter length in meters: "); // Prompt for meters
        double meters = scanner.nextDouble(); // Read meters
        System.out.printf("%.2f m = %.6f in%n", meters, UnitConvertorLength.convertMetersToInches(meters)); // Display m -> in

        System.out.print("Enter length in inches: "); // Prompt for inches
        double inches = scanner.nextDouble(); // Read inches
        System.out.printf("%.2f in = %.6f m%n", inches, UnitConvertorLength.convertInchesToMeters(inches)); // Display in -> m
        System.out.printf("%.2f in = %.6f cm%n", inches, UnitConvertorLength.convertInchesToCentimeters(inches)); // Display in -> cm

        scanner.close(); // Close Scanner to free memory
    }
}