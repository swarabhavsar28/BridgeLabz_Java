package JavaControlFlows.Level3;

/*
4. Create a program to check if a number is an Abundant Number.
Hint => 
1. An abundant number is an integer in which the sum of all the divisors of the number is greater than the number itself. For example,
Divisor of 12: 1, 2, 3, 4, 6
Sum of divisor: 1 + 2 + 3 + 4 + 6 = 16 > 12
1. Get an integer input for the number variable.
2. Create an integer variable sum with initial value 0.
3. Run a for loop from i = 1 to i < number.
4. Inside the loop, check if number is divisible by i.
5. If true, add i to sum.
6. Outside the loop Check if sum is greater than number.
7. If the sum is greater than the number, print Abundant Number. Otherwise, print Not an Abundant Number.

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class AbundantNumberCheck {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter an integer: "); // Ask the user for a whole number
        int number = scanner.nextInt(); // Store the user's input in 'number'

        int sum = 0; // Keep a running total of all divisors smaller than 'number'

        for (int i = 1; i < number; i++) { // Check every number from 1 up to one less than 'number'
            if (number % i == 0) { // Check if 'i' divides 'number' evenly with zero remainder
                sum += i; // Add the divisor to the running total
            }
        }

        if (sum > number) { // Check if the sum of divisors is greater than the original number
            System.out.println(number + " is an Abundant Number."); // Print that it is an Abundant Number
        } else { // Run if the sum is equal to or smaller than the number
            System.out.println(number + " is Not an Abundant Number."); // Print that it is not an Abundant Number
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
