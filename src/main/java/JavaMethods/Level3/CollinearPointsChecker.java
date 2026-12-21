package JavaMethods.Level3;

/*
10. Write a program to find whether 3 points are collinear using the slope formula and the area
of a triangle formula. Check A (2, 4), B (4, 6), and C (6, 8) as a sample.

Hint =>
a. Take inputs for 3 points: (x1, y1), (x2, y2), and (x3, y3).
b. Write a method to check collinearity using slopes:
   slopeAB = (y2 - y1) / (x2 - x1), slopeBC = (y3 - y2) / (x3 - x2), slopeAC = (y3 - y1) / (x3 - x1).
   Points are collinear if slopeAB == slopeBC == slopeAC (using cross-multiplication to safely handle vertical lines).
c. Write a method to check collinearity using the area of a triangle formula:
   area = 0.5 * |x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2)|; collinear if area == 0.

Explanation =>
Reads three 2D points, tests collinearity via cross-multiplied slope equality (avoiding division-by-zero
on vertical segments) and via the shoelace/determinant triangle area formula, and prints both results.

* Author: Swara Bhavsar
* Date: 21-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for collinearity checks using slope and triangle area formulas
public class CollinearPointsChecker {
    private static final double EPSILON = 1e-9; // Tolerance for floating-point comparisons

    // Check collinearity using slopes (cross-multiplied to avoid division by zero on vertical lines)
    public static boolean areCollinearBySlope(double x1, double y1, double x2, double y2, double x3, double y3) {
        double crossAB_BC = (y2 - y1) * (x3 - x2) - (y3 - y2) * (x2 - x1); // Equivalent to slopeAB == slopeBC
        double crossAB_AC = (y2 - y1) * (x3 - x1) - (y3 - y1) * (x2 - x1); // Equivalent to slopeAB == slopeAC
        return Math.abs(crossAB_BC) <= EPSILON && Math.abs(crossAB_AC) <= EPSILON; // True if all slopes match
    }

    // Compute triangle area using the determinant/shoelace formula
    public static double calculateTriangleArea(double x1, double y1, double x2, double y2, double x3, double y3) {
        double area = 0.5 * (x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2)); // Signed area
        return Math.abs(area); // Return non-negative area
    }

    // Check collinearity using the area of triangle formula (area == 0)
    public static boolean areCollinearByArea(double x1, double y1, double x2, double y2, double x3, double y3) {
        double area = calculateTriangleArea(x1, y1, x2, y2, x3, y3); // Compute area
        return area <= EPSILON; // Collinear when area is zero
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.println("Sample check: A(2, 4), B(4, 6), C(6, 8) -> "
                + (areCollinearBySlope(2, 4, 4, 6, 6, 8) && areCollinearByArea(2, 4, 4, 6, 6, 8)
                ? "Collinear" : "Not Collinear")); // Quick verification for sample points

        System.out.print("Enter x1: "); // Prompt for x1
        double x1 = scanner.nextDouble(); // Read x1
        System.out.print("Enter y1: "); // Prompt for y1
        double y1 = scanner.nextDouble(); // Read y1

        System.out.print("Enter x2: "); // Prompt for x2
        double x2 = scanner.nextDouble(); // Read x2
        System.out.print("Enter y2: "); // Prompt for y2
        double y2 = scanner.nextDouble(); // Read y2

        System.out.print("Enter x3: "); // Prompt for x3
        double x3 = scanner.nextDouble(); // Read x3
        System.out.print("Enter y3: "); // Prompt for y3
        double y3 = scanner.nextDouble(); // Read y3

        boolean slopeCollinear = areCollinearBySlope(x1, y1, x2, y2, x3, y3); // Slope check
        double area = calculateTriangleArea(x1, y1, x2, y2, x3, y3); // Area calculation
        boolean areaCollinear = areCollinearByArea(x1, y1, x2, y2, x3, y3); // Area check

        System.out.println("\nCollinear by slope formula: " + slopeCollinear); // Display slope result
        System.out.printf("Triangle area: %.4f%n", area); // Display computed area
        System.out.println("Collinear by area formula: " + areaCollinear); // Display area result

        scanner.close(); // Close Scanner to free memory
    }
}
