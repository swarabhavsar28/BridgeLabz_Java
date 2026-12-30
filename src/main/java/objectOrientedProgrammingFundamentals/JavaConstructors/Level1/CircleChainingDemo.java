package objectOrientedProgrammingFundamentals.JavaConstructors.Level1;

/*
Level 1 - 2. Circle Class (Constructor Chaining)
Write a Circle class with a radius attribute. Use constructor chaining to initialize radius
with default and user-provided values.

Hint =>
Chain the no-arg constructor to the parameterized constructor using this(...).

Explanation =>
Demonstrates constructor chaining with this() and guarded radius assignment.

* Author: Swara Bhavsar
* Date: 26-12-2026
*/
public class CircleChainingDemo {
    static class Circle {
        private double radius;

        public Circle() {
            this(1.0);
        }

        public Circle(double radius) {
            if (radius < 0.0) {
                throw new IllegalArgumentException("Radius cannot be negative.");
            }
            this.radius = radius;
        }

        public void displayRadius() {
            System.out.printf("Circle radius: %.2f%n", radius);
        }
    }

    public static void main(String[] args) {
        Circle c1 = new Circle();
        Circle c2 = new Circle(4.5);
        c1.displayRadius();
        c2.displayRadius();
    }
}
