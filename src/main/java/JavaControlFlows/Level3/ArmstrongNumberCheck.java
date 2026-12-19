package JavaControlFlows.Level3;

/*
1. Create a program to check if a number is Armstrong or not. Use the hints to show the steps clearly in the code
Hint => 
1. Armstrong Number is a number whose Sum of cubes of each digit results in the original number e.g. 153 = 1^3 + 5^3 + 3^3
2. Get an integer input and store it in the number variable define sum variable, initialize it to zero and originalNumber variable, and assign it to the input number variable
3. Use the while loop till the originalNumber is not equal to zero
4. In the while loop find the reminder number by using the modulus operator as in  number % 10. Find the cube of the number and add it to the sum variable
5. Again in while loop find the quotient of the number and assign it to the original number using number / 10 expression. This romoves the last digit of the original number.
6. Finally check if the number and the sum are the same, if same its an Armstrong number else not. So display accordingly

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class ArmstrongNumberCheck {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        // Step 2: Get integer input, initialize sum to 0, and copy input into originalNumber
        System.out.print("Enter a number: "); // Ask the user for a whole number
        int number = scanner.nextInt(); // Store the user's input in 'number'
        int sum = 0; // Store the running sum of cubed digits
        int originalNumber = number; // Keep a working copy so 'number' stays unchanged for comparison

        // Step 3: Loop until all digits of originalNumber have been processed
        while (originalNumber != 0) { // Keep running while there are digits left
            // Step 4: Get the last digit using % 10, cube it, and add to sum
            int remainder = originalNumber % 10; // Extract the last digit of originalNumber
            sum += remainder * remainder * remainder; // Cube the digit and add it to sum

            // Step 5: Remove the last digit using / 10
            originalNumber = originalNumber / 10; // Shift remaining digits right by dropping the last digit
        }

        // Step 6: Compare the sum of cubes with the original input number
        if (number == sum) { // Check if they are equal
            System.out.println(number + " is an Armstrong number."); // Confirm it is an Armstrong number
        } else { // Run if they do not match
            System.out.println(number + " is not an Armstrong number."); // State that it is not an Armstrong number
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
