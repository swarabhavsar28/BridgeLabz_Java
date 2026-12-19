package JavaControlFlows.Level2;

/*
10. Create a program to find the power of a number.

Hint =>
a. Get integer input for two variables named number and power.
b. Create a result variable with an initial value of 1.
c. Run a for loop from i = 1 to i <= power.
d. In each iteration of the loop, multiply the result with the number and assign the value to the result.
e. Finally, print the result

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class PowerOfNumber {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter the base number: "); // Ask the user for the base number
        int number = scanner.nextInt(); // Save the base number

        System.out.print("Enter the power: "); // Ask the user for the exponent/power
        int power = scanner.nextInt(); // Save the power

        long result = 1; // Start with 1 because multiplying by 1 does not change the result

        for (int i = 1; i <= power; i++) { // Repeat multiplication 'power' times
            result *= number; // Multiply the running result by the base number
        }

        System.out.println(number + " raised to the power " + power + " is: " + result); // Print the final answer

        scanner.close(); // Close the keyboard reader to free up memory
    }
}