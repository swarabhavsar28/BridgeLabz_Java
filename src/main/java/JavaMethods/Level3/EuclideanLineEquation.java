package JavaMethods.Level3;

/*
9. Write a program to compute the Euclidean distance between two points as well as the equation
of the line using those two points. Use Math functions Math.pow() and Math.sqrt().

Hint =>
1. Take inputs for 2 points (x1, y1) and (x2, y2).
2. Write a method to find the Euclidean distance between two points:
   sqrt((x2 - x1)^2 + (y2 - y1)^2).
3. Write a method to find the equation of a line given two points, computing slope
   m = (y2 - y1) / (x2 - x1) and y-intercept b = y1 - m * x1, and returning {m, b}.

Explanation =>
Reads coordinates (x1, y1) and (x2, y2), calculates the Euclidean distance using Math.pow()
and Math.sqrt(), guards against vertical lines (x2 == x1) before computing slope m and
intercept b, and prints both the distance and the y = mx + b equation.

* Author: Swara Bhavsar
* Date: 21-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for Euclidean distance and line equation calculations
public class EuclideanLineEquation {
    // Compute Euclidean distance between (x1, y1) and (x2, y2)
    public static double calculateDistance(double x1, double y1, double x2, double y2) {
        double dx = Math.pow(x2 - x1, 2); // Square of horizontal difference
        double dy = Math.pow(y2 - y1, 2); // Square of vertical difference
        return Math.sqrt(dx + dy); // Square root of sum of squares
    }

    // Compute slope m and y-intercept b as {m, b}; returns null for vertical lines
    public static double[] findLineEquation(double x1, double y1, double x2, double y2) {
        if (Double.compare(x1, x2) == 0) { // Vertical line has undefined slope
            return null; // Signal no finite y = mx + b representation
        }
        double slope = (y2 - y1) / (x2 - x1); // m = (y2 - y1) / (x2 - x1)
        double intercept = y1 - slope * x1; // b = y1 - m * x1
        return new double[]{slope, intercept}; // Return {m, b}
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter x1: "); // Prompt for x1
        double x1 = scanner.nextDouble(); // Read x1

        System.out.print("Enter y1: "); // Prompt for y1
        double y1 = scanner.nextDouble(); // Read y1

        System.out.print("Enter x2: "); // Prompt for x2
        double x2 = scanner.nextDouble(); // Read x2

        System.out.print("Enter y2: "); // Prompt for y2
        double y2 = scanner.nextDouble(); // Read y2

        double distance = calculateDistance(x1, y1, x2, y2); // Compute distance
        double[] lineParams = findLineEquation(x1, y1, x2, y2); // Compute slope and intercept

        System.out.printf("%nEuclidean distance: %.4f%n", distance); // Display distance

        if (lineParams == null) { // Handle vertical or coincident points
            if (Double.compare(y1, y2) == 0) { // Same point
                System.out.println("Points are identical; line equation is undefined."); // Report degenerate input
            } else { // Vertical line x = c
                System.out.printf("Vertical line: x = %.4f (slope and y-intercept undefined)%n", x1); // Report vertical line
            }
        } else { // Non-vertical line
            double m = lineParams[0]; // Extract slope
            double b = lineParams[1]; // Extract y-intercept
            String sign = b >= 0 ? "+" : "-"; // Format sign cleanly
            System.out.printf("Line equation: y = %.4fx %s %.4f%n", m, sign, Math.abs(b)); // Print y = mx + b
        }

        scanner.close(); // Close Scanner to free memory
    }
}
