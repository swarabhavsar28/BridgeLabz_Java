package JavaMethods.Level2;

/*
9. Write a program to take user input for 5 numbers and check whether a number is positive or
negative. Further for positive numbers check if the number is even or odd. Finally compare
the first and last elements of the array and display if they are equal, greater, or less

Hint =>
a. Write a Method to Check whether the number is positive or negative
b. Write a Method to check whether the number is even or odd
c. Write a Method to compare two numbers and return 1 if number1 > number2 or 0 if both
   are equal or -1 if number1 < number2
d. In the main program, Loop through the array using the length call the method
   isPositive() and if positive call method isEven() and print accordingly
e. If the number is negative, print negative.
f. Finally compare the first and last element of the array by calling the method compare()
   and display if they are equal, greater, or less

* Author: Swara Bhavsar
* Date: 21-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool to read keyboard input

// Main container for the program
public class NumberArrayAnalysis {
    // Returns true if number is positive (> 0), false otherwise
    public static boolean isPositive(int number) {
        return number > 0; // Check positivity
    }

    // Returns true if number is even, false if odd
    public static boolean isEven(int number) {
        return number % 2 == 0; // Check divisibility by 2
    }

    // Compares two numbers: 1 if number1 > number2, 0 if equal, -1 if number1 < number2
    public static int compare(int number1, int number2) {
        if (number1 > number2) { // First greater than second
            return 1; // Return 1
        } else if (number1 == number2) { // Both equal
            return 0; // Return 0
        } else { // First less than second
            return -1; // Return -1
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        int[] numbers = new int[5]; // Store 5 user-entered integers

        for (int i = 0; i < numbers.length; i++) { // Collect all 5 numbers
            System.out.print("Enter number " + (i + 1) + ": "); // Prompt for number
            numbers[i] = scanner.nextInt(); // Store number in array
        }

        System.out.println("\n--- Number Analysis ---"); // Print section heading
        for (int i = 0; i < numbers.length; i++) { // Analyze each element using array length
            int current = numbers[i]; // Read current element
            if (isPositive(current)) { // Check if positive
                String parity = isEven(current) ? "even" : "odd"; // Determine even/odd
                System.out.println("Element " + (i + 1) + " (" + current + "): positive and " + parity); // Display result
            } else if (current < 0) { // Negative number
                System.out.println("Element " + (i + 1) + " (" + current + "): negative"); // Display negative
            } else { // Zero edge case
                System.out.println("Element " + (i + 1) + " (" + current + "): zero"); // Display zero
            }
        }

        int first = numbers[0]; // First element
        int last = numbers[numbers.length - 1]; // Last element
        int comparison = compare(first, last); // Compare first and last elements

        System.out.print("\nFirst vs Last element (" + first + " vs " + last + "): "); // Print comparison header
        if (comparison == 0) { // Equal
            System.out.println("equal"); // Display equal
        } else if (comparison > 0) { // Greater
            System.out.println("greater"); // Display greater
        } else { // Less
            System.out.println("less"); // Display less
        }

        scanner.close(); // Close Scanner to free up memory
    }
}