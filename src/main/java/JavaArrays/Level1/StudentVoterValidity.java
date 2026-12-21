package JavaArrays.Level1;

/*
 * Program: StudentVoterValidity
 * Description: Reads the ages of 10 students into an array and checks whether
 *              each student is eligible to vote (age 18 or above).
 *
 * Logic:
 * a. Create a Scanner to read keyboard input.
 * b. Declare an integer array of size 10 to store student ages.
 * c. Use a standard for loop to take 10 age inputs from the user.
 * d. Use an enhanced for loop to check each age:
 *    - If negative, print "Invalid age".
 *    - If 18 or older, print that the student can vote.
 *    - Otherwise, print that the student cannot vote.
 *
 * Author: Swara Bhavsar
 * Date: 19-12-2026
 */
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class StudentVoterValidity {
    // Starting point where the program begins running
    static void main() {
        Scanner sc = new Scanner(System.in); // Create a reader connected to the keyboard
        int[] arr = new int[10]; // Create an array to hold 10 student ages

        // Loop through index 0 to 9 to collect each student's age
        for (int i = 0; i < 10; i++) {
            arr[i] = sc.nextInt(); // Store the entered age at position i
        }

        // Loop through every age stored in the array
        for (int j : arr) {
            if (j < 0) { // Check if the age is negative
                System.out.println("Invalid age"); // Print error message for invalid input
            } else if (j >= 18) { // Check if the student is 18 or older
                System.out.println("The student with the age " + j + " can vote"); // Print eligible message
            } else { // Runs when the age is between 0 and 17
                System.out.println("The student with age " + j + " cannot vote"); // Print not eligible message
            }
        }
    }
}