package JavaArrays.Level1;

/*
4. Store up to 10 positive numbers in an array (stopping early on 0 or negative), then print all entries and their sum.

Hint =>
a. Create a double[10] array, total = 0.0, and index = 0.
b. Use while (true) to read values; break if value <= 0 or index == 10.
c. Store valid values, increment index, then sum them with a for loop and print.

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class StoreNumbersAndSum {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        double[] numbers = new double[10]; // Create an array that can hold at most 10 numbers
        double total = 0.0; // Track the running sum starting at 0.0
        int index = 0; // Track how many valid numbers have been saved

        while (true) { // Keep asking for numbers until a stop condition triggers
            if (index == numbers.length) { // Stop if all 10 slots are already full
                break; // Exit the loop
            }

            System.out.print("Enter a positive number (0 or negative to stop): "); // Prompt the user
            double value = scanner.nextDouble(); // Read the typed number

            if (value <= 0) { // Stop if the user enters zero or a negative value
                break; // Exit the loop
            }

            numbers[index] = value; // Store the valid number in the next open slot
            index++; // Advance the counter for the next slot
        }

        System.out.println("Stored numbers:"); // Print a label before listing entries
        for (int i = 0; i < index; i++) { // Loop only over the slots that were actually filled
            System.out.println(numbers[i]); // Print each stored number
            total += numbers[i]; // Add the number to the final sum
        }

        System.out.println("Total = " + total); // Print the combined sum

        scanner.close(); // Close the keyboard reader to free up memory
    }
}