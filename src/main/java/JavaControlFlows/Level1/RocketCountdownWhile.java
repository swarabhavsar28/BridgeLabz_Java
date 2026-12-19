package JavaControlFlows.Level1;

/*
8. Write a program to count down the number from the user input value to 1 using a while loop for a rocket launch

Hint =>
a. Create a variable counter to take user inputted value for the countdown.
b. Use the while loop to check if the counter is 1
c. Inside a while loop, print the value of the counter and decrement the counter.

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class RocketCountdownWhile {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter countdown start number: "); // Ask the user where to start the countdown
        int counter = scanner.nextInt(); // Save the starting number in counter

        while (counter >= 1) { // Keep looping as long as counter is 1 or greater (stops before 1 if counter starts below 1)
            System.out.println(counter); // Print the current countdown number
            counter--; // Reduce counter by 1 for the next step
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
