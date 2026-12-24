package objectOrientedProgrammingFundamentals.JavaClassAndObject.Level1;

/*
Level 1 - 2. Program to Compute Area of a Circle
Create a Circle class with an attribute radius. Add methods to calculate and display the area
and circumference of the circle.

Hint =>
Store radius privately, validate non-negative values, and compute area = PI * r^2 and
circumference = 2 * PI * r.

Explanation =>
Encapsulates circle radius with defensive validation and provides methods to compute and
display area and circumference.

* Author: Swara Bhavsar
* Date: 24-12-2026
*/
// Main container for Circle geometry calculations
public class CircleGeometryDemo {
    // Encapsulated Circle model
    static class Circle {
        private double radius; // Circle radius

        // Constructor with non-negative validation
        public Circle(double radius) {
            setRadius(radius); // Delegate to guarded setter
        }

        public double getRadius() { return radius; } // Read radius

        public void setRadius(double radius) {
            if (radius < 0.0) { // Reject negative radius
                throw new IllegalArgumentException("Radius cannot be negative."); // Guard error
            }
            this.radius = radius; // Assign valid radius
        }

        public double calculateArea() {
            return Math.PI * radius * radius; // Area formula
        }

        public double calculateCircumference() {
            return 2.0 * Math.PI * radius; // Circumference formula
        }

        public void displayDetails() {
            System.out.printf("Radius       : %.2f%n", radius); // Print radius
            System.out.printf("Area         : %.2f%n", calculateArea()); // Print area
            System.out.printf("Circumference: %.2f%n", calculateCircumference()); // Print circumference
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Circle circle = new Circle(7.0); // Create circle object
        circle.displayDetails(); // Display area and circumference
    }
}
