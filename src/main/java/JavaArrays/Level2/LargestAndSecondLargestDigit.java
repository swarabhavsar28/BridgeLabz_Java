package JavaArrays.Level2;

/*
3. Create a program to store the digits of the number in an array and find the largest and second largest element of the array.

Hint =>
a. Create a number variable and Take user input.
b. Define an array to store the digits. Set the size of the array to maxDigit variable initially set to 10
c. Create an integer variable index with the value 0 to reflect the array index.
d. Use a loop to iterate until the number is not equal to 0.
e. Remove the last digit from the number in each iteration and add it to the array.
f. Increment the index by 1 in each iteration and if the index count equals maxDigit then break out of the loop and the remaining digits are not added to the array
g. Define variable to store largest and second largest digit and initialize it to zero
h. Loop through the array and use conditional statements to find the largest and second largest number in the array
i. Finally display the largest and second-largest number

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class LargestAndSecondLargestDigit {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a number: "); // Ask the user for a whole number
        int number = Math.abs(scanner.nextInt()); // Read the number and use its positive magnitude for digit extraction

        int maxDigit = 10; // Maximum number of digits to store in the array
        int[] digits = new int[maxDigit]; // Array to hold extracted digits
        int index = 0; // Track how many digits have been stored

        while (number != 0) { // Repeat until no digits remain
            digits[index] = number % 10; // Extract the last digit and store it in the array
            number = number / 10; // Remove the last digit from the number
            index++; // Move to the next array slot

            if (index == maxDigit) { // Stop if the array has reached its maximum capacity
                break; // Exit the loop without storing remaining digits
            }
        }

        int largest = 0; // Track the largest digit found
        int secondLargest = 0; // Track the second largest digit found

        for (int i = 0; i < index; i++) { // Inspect only the digits stored in the array
            int current = digits[i]; // Grab the current digit
            if (current > largest) { // Check if this digit beats the current largest
                secondLargest = largest; // Demote the old largest to second largest
                largest = current; // Update largest
            } else if (current > secondLargest && current != largest) { // Check if it fits between largest and second largest
                secondLargest = current; // Update second largest
            }
        }

        System.out.println("Largest digit: " + largest); // Print the largest digit
        System.out.println("Second largest digit: " + secondLargest); // Print the second largest digit

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
