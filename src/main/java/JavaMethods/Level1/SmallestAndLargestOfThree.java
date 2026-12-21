package JavaMethods.Level1;

/*
8. Write a program to find the smallest and the largest of the 3 numbers.
Hint =>
a. Take user input for 3 numbers
b. Write a single method to find the smallest and largest of the three numbers
public static int[] findSmallestAndLargest(int number1, int number2, int number3)

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool to read keyboard input

// Main container for the program
public class SmallestAndLargestOfThree {
    // Method returning {smallest, largest} for three integers
    public static int[] findSmallestAndLargest(int number1, int number2, int number3) {
        int smallest = number1; // Assume first value is smallest initially
        int largest = number1; // Assume first value is largest initially

        if (number2 < smallest) smallest = number2; // Update smallest for number2
        if (number3 < smallest) smallest = number3; // Update smallest for number3

        if (number2 > largest) largest = number2; // Update largest for number2
        if (number3 > largest) largest = number3; // Update largest for number3

        return new int[]{smallest, largest}; // Return both values in a 2-element array
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter number 1: "); // Prompt for first number
        int number1 = scanner.nextInt(); // Read number1

        System.out.print("Enter number 2: "); // Prompt for second number
        int number2 = scanner.nextInt(); // Read number2

        System.out.print("Enter number 3: "); // Prompt for third number
        int number3 = scanner.nextInt(); // Read number3

        int[] result = findSmallestAndLargest(number1, number2, number3); // Compute bounds
        System.out.println("Smallest: " + result[0]); // Print smallest
        System.out.println("Largest: " + result[1]); // Print largest

        scanner.close(); // Close Scanner to free memory
    }
}
