package JavaMethods.Level1;

/*
3. Create a program to find the maximum number of handshakes among N number of students.

Hint =>
a. Get integer input for numberOfStudents variable.
b. Use the combination = (n * (n - 1)) / 2 formula to calculate the maximum number of possible handshakes.
c. Display the number of possible handshakes.

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class MaxHandshakesDisplay {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter number of students: "); // Prompt for numberOfStudents
        int numberOfStudents = scanner.nextInt(); // Store student count

        int possibleHandshakes = (numberOfStudents * (numberOfStudents - 1)) / 2; // Calculate combination formula
        System.out.println("Number of possible handshakes: " + possibleHandshakes); // Display the result

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
