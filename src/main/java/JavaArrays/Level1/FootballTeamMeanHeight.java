package JavaArrays.Level1;

/*
6. Mean height of 11 football team players calculated from an array of heights.

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class FootballTeamMeanHeight {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        double[] heights = new double[11]; // Create an array to hold heights for 11 players
        double sum = 0.0; // Track the combined height of all players

        for (int i = 0; i < heights.length; i++) { // Loop through all 11 player slots
            System.out.print("Enter height for player " + (i + 1) + ": "); // Prompt for the player's height
            heights[i] = scanner.nextDouble(); // Store the height in the array
            sum += heights[i]; // Add the height to the running total
        }

        double mean = sum / heights.length; // Compute the average height across all 11 players
        System.out.println("Mean height of the football team: " + mean); // Print the result

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
