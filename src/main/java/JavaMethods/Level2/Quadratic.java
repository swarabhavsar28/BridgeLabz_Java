package JavaMethods.Level2;

/*
11. Write a program Quadratic to find the roots of the equation ax^2 + bx + c. Use Math
functions Math.pow() and Math.sqrt()

Hint =>
a. Take a, b, and c as input values to find the roots of x.
b. Compute discriminant delta = b^2 - 4 * a * c (note: standard discriminant is minus 4ac).
   - If delta > 0: two real roots (-b + sqrt(delta)) / (2 * a) and (-b - sqrt(delta)) / (2 * a)
   - If delta == 0: one real root -b / (2 * a)
   - If delta < 0: return an empty array (no real roots)
c. Write a Method to find the roots of a quadratic equation and return the roots

* Author: Swara Bhavsar
* Date: 21-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for quadratic root calculation
public class Quadratic {
    // Computes real roots of ax^2 + bx + c: length 2 for delta > 0, length 1 for delta == 0, length 0 for delta < 0
    public static double[] findRoots(double a, double b, double c) {
        double delta = Math.pow(b, 2) - 4.0 * a * c; // Discriminant b^2 - 4ac

        if (delta > 0) { // Two distinct real roots
            double sqrtDelta = Math.sqrt(delta); // Compute square root of discriminant
            double root1 = (-b + sqrtDelta) / (2.0 * a); // First root
            double root2 = (-b - sqrtDelta) / (2.0 * a); // Second root
            return new double[]{root1, root2}; // Return both roots
        } else if (delta == 0) { // One repeated real root
            double root = -b / (2.0 * a); // Single root
            return new double[]{root}; // Return single root in array
        } else { // Complex/non-real roots
            return new double[0]; // Return empty array as hinted
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter a: "); // Prompt for coefficient a
        double a = scanner.nextDouble(); // Read a

        if (a == 0) { // Guard against degenerate linear equation
            System.out.println("Coefficient 'a' must be non-zero for a quadratic equation."); // Inform user
            scanner.close(); // Close Scanner before exiting
            return; // Stop early
        }

        System.out.print("Enter b: "); // Prompt for coefficient b
        double b = scanner.nextDouble(); // Read b

        System.out.print("Enter c: "); // Prompt for coefficient c
        double c = scanner.nextDouble(); // Read c

        double[] roots = findRoots(a, b, c); // Compute roots

        if (roots.length == 2) { // Two real roots
            System.out.printf("Two real roots: root1 = %.4f, root2 = %.4f%n", roots[0], roots[1]); // Print roots
        } else if (roots.length == 1) { // One real root
            System.out.printf("One real root: root = %.4f%n", roots[0]); // Print root
        } else { // No real roots
            System.out.println("No real roots (discriminant is negative)."); // Print message
        }

        scanner.close(); // Close Scanner to free memory
    }
}
