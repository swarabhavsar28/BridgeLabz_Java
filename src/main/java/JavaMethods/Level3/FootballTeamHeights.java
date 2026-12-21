package JavaMethods.Level3;

/*
1. Football team height analysis (shortest, tallest, mean) using an array of 11 random heights in [150, 250] cm.

* Author: Swara Bhavsar
* Date: 21-12-2026
*/
import java.util.Arrays; // Bring in Arrays utility to display generated heights

// Main container for football team height statistics
public class FootballTeamHeights {
    private static final int TEAM_SIZE = 11; // Number of players on the team
    private static final int MIN_HEIGHT = 150; // Minimum height in cm
    private static final int MAX_HEIGHT = 250; // Maximum height in cm

    // Compute the sum of all heights in the array
    public static int sumHeights(int[] heights) {
        int sum = 0; // Accumulate total height
        for (int h : heights) { // Sum every player's height
            sum += h; // Add height
        }
        return sum; // Return total
    }

    // Compute the mean height of the team
    public static double meanHeight(int[] heights) {
        return (double) sumHeights(heights) / heights.length; // Divide total by count
    }

    // Find the shortest height in the array
    public static int shortestHeight(int[] heights) {
        int min = heights[0]; // Start with first player
        for (int i = 1; i < heights.length; i++) { // Check remaining players
            if (heights[i] < min) { // Found shorter player
                min = heights[i]; // Update minimum
            }
        }
        return min; // Return shortest height
    }

    // Find the tallest height in the array
    public static int tallestHeight(int[] heights) {
        int max = heights[0]; // Start with first player
        for (int i = 1; i < heights.length; i++) { // Check remaining players
            if (heights[i] > max) { // Found taller player
                max = heights[i]; // Update maximum
            }
        }
        return max; // Return tallest height
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        int[] heights = new int[TEAM_SIZE]; // Store 11 player heights
        for (int i = 0; i < heights.length; i++) { // Populate random heights in [150, 250]
            heights[i] = (int) (Math.random() * (MAX_HEIGHT - MIN_HEIGHT + 1)) + MIN_HEIGHT; // Generate random cm value
        }

        int total = sumHeights(heights); // Compute sum
        double mean = meanHeight(heights); // Compute mean
        int shortest = shortestHeight(heights); // Compute shortest
        int tallest = tallestHeight(heights); // Compute tallest

        System.out.println("Player heights (cm): " + Arrays.toString(heights)); // Print all heights
        System.out.println("Sum of heights: " + total + " cm"); // Print sum
        System.out.printf("Mean height: %.2f cm%n", mean); // Print mean
        System.out.println("Shortest height: " + shortest + " cm"); // Print shortest
        System.out.println("Tallest height: " + tallest + " cm"); // Print tallest
    }
}