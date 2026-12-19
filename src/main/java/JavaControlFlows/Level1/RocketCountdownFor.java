package JavaControlFlows.Level1;

/*
9. Rewrite program 8 to do the countdown using the for-loop

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class RocketCountdownFor {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter countdown start number: "); // Ask the user where to start the countdown
        int start = scanner.nextInt(); // Save the starting number entered by the user

        for (int counter = start; counter >= 1; counter--) { // Start at 'start', repeat while >= 1, and subtract 1 each time
            System.out.println(counter); // Print the current countdown number
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}