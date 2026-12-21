package JavaMethods.Level1;

/*
4. An athlete runs in a triangular park with sides provided as input by the user in meters. If the
athlete wants to complete a 5 km run, then how many rounds must the athlete complete

Hint =>
a. Take user input for 3 sides of a triangle
b. The perimeter of a triangle is the addition of all sides and rounds is distance/perimeter
c. Write a Method to compute the number of rounds user needs to do to complete 5km run

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class TriangularParkRounds {
    // Method to compute how many rounds are required to cover 5 km (5000 meters)
    public static double calculateRounds(double side1, double side2, double side3) {
        double perimeter = side1 + side2 + side3; // Sum all three sides of the triangle
        double distanceInMeters = 5000.0; // Convert 5 km into meters
        return distanceInMeters / perimeter; // Divide total distance by perimeter
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter side 1 (meters): "); // Prompt for first side
        double side1 = scanner.nextDouble(); // Read first side

        System.out.print("Enter side 2 (meters): "); // Prompt for second side
        double side2 = scanner.nextDouble(); // Read second side

        System.out.print("Enter side 3 (meters): "); // Prompt for third side
        double side3 = scanner.nextDouble(); // Read third side

        if (side1 <= 0 || side2 <= 0 || side3 <= 0) { // Reject non-positive side lengths
            System.out.println("All sides must be positive values."); // Report invalid input
            scanner.close(); // Close the keyboard reader before exiting
            return; // Exit early
        }

        double rounds = calculateRounds(side1, side2, side3); // Compute number of rounds
        System.out.printf("Rounds needed to complete 5 km: %.2f%n", rounds); // Print formatted result

        scanner.close(); // Close the keyboard reader to free up memory
    }
}