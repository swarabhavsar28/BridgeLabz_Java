package JavaMethods.Level2;

/*
4. Extend or Create a UnitConvertor utility class with static methods to convert:
   - Kilometers to miles (km2miles = 0.621371)
   - Miles to kilometers (miles2km = 1.60934)
   - Meters to feet (meters2feet = 3.28084)
   - Feet to meters (feet2meters = 0.3048)

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool to read keyboard input

// Utility class containing static unit-conversion methods
class UnitConvertor {
    // Convert kilometers to miles
    public static double convertKmToMiles(double km) {
        double km2miles = 0.621371; // Conversion factor from km to miles
        return km * km2miles; // Return converted distance
    }

    // Convert miles to kilometers
    public static double convertMilesToKm(double miles) {
        double miles2km = 1.60934; // Conversion factor from miles to km
        return miles * miles2km; // Return converted distance
    }

    // Convert meters to feet
    public static double convertMetersToFeet(double meters) {
        double meters2feet = 3.28084; // Conversion factor from meters to feet
        return meters * meters2feet; // Return converted length
    }

    // Convert feet to meters
    public static double convertFeetToMeters(double feet) {
        double feet2meters = 0.3048; // Conversion factor from feet to meters
        return feet * feet2meters; // Return converted length
    }
}

// Main container to test and demonstrate the UnitConvertor utility class
public class UnitConvertorDemo {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter distance in kilometers: "); // Prompt for km
        double km = scanner.nextDouble(); // Read km
        System.out.printf("%.2f km = %.6f miles%n", km, UnitConvertor.convertKmToMiles(km)); // Display km -> miles

        System.out.print("Enter distance in miles: "); // Prompt for miles
        double miles = scanner.nextDouble(); // Read miles
        System.out.printf("%.2f miles = %.6f km%n", miles, UnitConvertor.convertMilesToKm(miles)); // Display miles -> km

        System.out.print("Enter length in meters: "); // Prompt for meters
        double meters = scanner.nextDouble(); // Read meters
        System.out.printf("%.2f m = %.6f ft%n", meters, UnitConvertor.convertMetersToFeet(meters)); // Display m -> ft

        System.out.print("Enter length in feet: "); // Prompt for feet
        double feet = scanner.nextDouble(); // Read feet
        System.out.printf("%.2f ft = %.6f m%n", feet, UnitConvertor.convertFeetToMeters(feet)); // Display ft -> m

        scanner.close(); // Close Scanner to free memory
    }
}
