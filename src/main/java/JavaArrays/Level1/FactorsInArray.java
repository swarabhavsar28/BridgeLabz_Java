package JavaArrays.Level1;

/*
8. Create a program to find the factors of a number taken as user input, store the factors in an array, and display the factors

Hint =>
1. Take the input for a number
2. Find the factors of the number and save them in an array. For this create integer variable maxFactor and initialize to 10, factors array of size maxFactor and index variable to reflect the index of the array.
3. To find factors loop through the numbers from 1 to the number, find the factors, and add them to the array element by incrementing the index. If the index is equal to maxIndex, then need factors array to store more elements
4. To store more elements, reset the maxIndex to twice its size, use the temp array to store the elements from the factors array, and eventually assign the factors array to the temp array
5. Finally, Display the factors of the number

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class FactorsInArray {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a positive integer: "); // Ask the user for a whole number
        int number = scanner.nextInt(); // Store the input number

        if (number <= 0) { // Make sure the input is a positive integer
            System.out.println("Please enter a positive integer greater than 0."); // Inform the user
            scanner.close(); // Close the keyboard reader before exiting
            return; // Stop the program early
        }

        int maxFactor = 10; // Initial capacity of the factors array
        int[] factors = new int[maxFactor]; // Array to store discovered factors
        int index = 0; // Track how many factors have been stored so far

        for (int i = 1; i <= number; i++) { // Check every number from 1 up to 'number'
            if (number % i == 0) { // Check if 'i' divides 'number' evenly with zero remainder
                if (index == maxFactor) { // Check if the array has run out of room
                    maxFactor = maxFactor * 2; // Double the maximum capacity
                    int[] temp = new int[maxFactor]; // Create a larger temporary array
                    for (int j = 0; j < factors.length; j++) { // Copy existing factors into temp
                        temp[j] = factors[j]; // Transfer each stored factor
                    }
                    factors = temp; // Replace the old array reference with the larger array
                }
                factors[index] = i; // Save the factor in the next available slot
                index++; // Move the index forward for the next factor
            }
        }

        System.out.print("Factors of " + number + ": "); // Print the output label
        for (int i = 0; i < index; i++) { // Loop only through the filled slots
            System.out.print(factors[i] + (i < index - 1 ? ", " : "")); // Print each factor separated by commas
        }
        System.out.println(); // End the output line

        scanner.close(); // Close the keyboard reader to free up memory
    }
}