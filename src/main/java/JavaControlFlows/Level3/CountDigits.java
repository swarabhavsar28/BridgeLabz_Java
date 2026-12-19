package JavaControlFlows.Level3;

/*
2. Count the number of digits in an integer entered by the user.

Hint =>
a. Read an integer into 'number'.
b. Initialize 'count' to 0.
c. Loop while 'number' is not 0.
d. Drop the last digit each time.
e. Increment 'count' by 1 each time.
f. Print 'count'.

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class CountDigits {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter an integer: "); // Ask the user for a whole number
        int number = scanner.nextInt(); // Store the user's input

        int count = 0; // Keep track of how many digits we find
        int workingNumber = Math.abs(number); // Work with a positive copy so negative signs do not confuse digit counting

        if (workingNumber == 0) { // Handle 0 as a special case since 0 itself has one digit
            count = 1; // Set digit count to 1
        } else { // Count digits for any non-zero number
            while (workingNumber != 0) { // Keep looping while digits remain
                workingNumber = workingNumber / 10; // Remove the last digit by dividing by 10
                count++; // Add 1 to the digit counter
            }
        }

        System.out.println("Number of digits in " + number + " is: " + count); // Display the final count

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
