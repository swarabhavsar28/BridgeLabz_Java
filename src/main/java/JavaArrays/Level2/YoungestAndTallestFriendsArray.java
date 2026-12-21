package JavaArrays.Level2;

/*
2. Create a program to find the youngest friends among 3 Amar, Akbar, and Anthony based on their ages and the tallest among the friends based on their heights

Hint =>
a. Take user input for age and height for the 3 friends and store it in two arrays each to store the values for age and height of the 3 friends
b. Loop through the array and find the youngest of the 3 friends and the tallest of the 3 friends
c. Finally display the youngest and tallest of the 3 friends

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class YoungestAndTallestFriendsArray {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        String[] names = {"Amar", "Akbar", "Anthony"}; // Store the names of the 3 friends
        int[] ages = new int[3]; // Array to store the ages of the 3 friends
        double[] heights = new double[3]; // Array to store the heights of the 3 friends

        for (int i = 0; i < 3; i++) { // Collect age and height for each friend
            System.out.print("Enter " + names[i] + "'s age: "); // Ask for the friend's age
            ages[i] = scanner.nextInt(); // Save the age in the ages array

            System.out.print("Enter " + names[i] + "'s height (in cm): "); // Ask for the friend's height
            heights[i] = scanner.nextDouble(); // Save the height in the heights array
        }

        int youngestIndex = 0; // Assume the first friend is the youngest initially
        int tallestIndex = 0; // Assume the first friend is the tallest initially

        for (int i = 1; i < 3; i++) { // Compare the remaining friends against the current leaders
            if (ages[i] < ages[youngestIndex]) { // Check if this friend is younger
                youngestIndex = i; // Update the youngest friend's index
            }
            if (heights[i] > heights[tallestIndex]) { // Check if this friend is taller
                tallestIndex = i; // Update the tallest friend's index
            }
        }

        System.out.println("Youngest friend: " + names[youngestIndex] + " (Age: " + ages[youngestIndex] + ")"); // Display youngest friend
        System.out.println("Tallest friend: " + names[tallestIndex] + " (Height: " + heights[tallestIndex] + " cm)"); // Display tallest friend

        scanner.close(); // Close the keyboard reader to free up memory
    }
}