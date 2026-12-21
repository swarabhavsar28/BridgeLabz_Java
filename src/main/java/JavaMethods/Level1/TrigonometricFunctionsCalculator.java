package JavaMethods.Level1;

/*
12. Write a program to calculate various trigonometric functions using Math class given an angle in degrees
Hint =>
1. Method to calculate various trigonometric functions, Firstly convert to radians and then use Math function to find sine, cosine and tangent.
public double[] calculateTrigonometricFunctions(double angle)

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class TrigonometricFunctionsCalculator {
    // Instance method returning {sine, cosine, tangent} for an angle in degrees
    public double[] calculateTrigonometricFunctions(double angle) {
        double radians = Math.toRadians(angle); // Convert angle from degrees to radians
        double sine = Math.sin(radians); // Compute sine using Math.sin
        double cosine = Math.cos(radians); // Compute cosine using Math.cos
        double tangent = Math.tan(radians); // Compute tangent using Math.tan
        return new double[]{sine, cosine, tangent}; // Return all three values in an array
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter angle in degrees: "); // Prompt for the angle
        double angle = scanner.nextDouble(); // Read angle in degrees

        TrigonometricFunctionsCalculator calculator = new TrigonometricFunctionsCalculator(); // Instantiate to call method
        double[] results = calculator.calculateTrigonometricFunctions(angle); // Compute trigonometric values

        System.out.printf("Angle: %.2f degrees%n", angle); // Display input angle
        System.out.printf("Sine: %.6f%n", results[0]); // Display sine
        System.out.printf("Cosine: %.6f%n", results[1]); // Display cosine

        if (Math.abs(results[1]) < 1e-12) { // Flag near-vertical angles where tangent blows up
            System.out.println("Tangent: Undefined (cosine is approximately 0)"); // Handle 90 / 270 degree cases cleanly
        } else { // Standard tangent output
            System.out.printf("Tangent: %.6f%n", results[2]); // Display tangent
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}