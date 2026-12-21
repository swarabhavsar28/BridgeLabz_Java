package JavaMethods.Level2;

/*
8. Create a program to find the youngest friends among 3 Amar, Akbar and Anthony based on
their ages and tallest among the friends based on their heights and display it

Hint =>
a. Take user input for age and height for the 3 friends and store it in two arrays each to
   store the values for age and height of the 3 friends
b. Write a Method to find the youngest of the 3 friends
c. Write a Method to find the tallest of the 3 friends

* Author: Swara Bhavsar
* Date: 21-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool to read keyboard input

// Main container for the program
public class FriendsAgeAndHeight {
    // Method returning the index of the youngest friend
    public static int findYoungestIndex(int[] ages) {
        int minIndex = 0; // Assume first friend is youngest initially
        for (int i = 1; i < ages.length; i++) { // Compare remaining friends
            if (ages[i] < ages[minIndex]) { // Found a younger friend
                minIndex = i; // Update index
            }
        }
        return minIndex; // Return index of youngest friend
    }

    // Method returning the index of the tallest friend
    public static int findTallestIndex(double[] heights) {
        int maxIndex = 0; // Assume first friend is tallest initially
        for (int i = 1; i < heights.length; i++) { // Compare remaining friends
            if (heights[i] > heights[maxIndex]) { // Found a taller friend
                maxIndex = i; // Update index
            }
        }
        return maxIndex; // Return index of tallest friend
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        String[] friends = {"Amar", "Akbar", "Anthony"}; // Friend names
        int[] ages = new int[3]; // Store ages of the 3 friends
        double[] heights = new double[3]; // Store heights of the 3 friends

        for (int i = 0; i < friends.length; i++) { // Collect age and height for each friend
            System.out.print("Enter age of " + friends[i] + ": "); // Prompt for age
            ages[i] = scanner.nextInt(); // Store age

            System.out.print("Enter height (in cm or meters) of " + friends[i] + ": "); // Prompt for height
            heights[i] = scanner.nextDouble(); // Store height
        }

        int youngestIdx = findYoungestIndex(ages); // Locate youngest friend
        int tallestIdx = findTallestIndex(heights); // Locate tallest friend

        System.out.println("\nYoungest friend: " + friends[youngestIdx] + " (Age: " + ages[youngestIdx] + ")"); // Display youngest
        System.out.println("Tallest friend: " + friends[tallestIdx] + " (Height: " + heights[tallestIdx] + ")"); // Display tallest

        scanner.close(); // Close Scanner to free up memory
    }
}