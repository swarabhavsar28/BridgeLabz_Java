package JavaMethods.Level1;

/*
2. Create a program to find the maximum number of handshakes among N number of students.

Hint =>
a. Get integer input for number of students
b. Use the combination = (n * (n - 1)) / 2 formula to calculate the maximum number of possible handshakes.
c. Write a method to use the combination formulae to calculate the number of handshakes

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class MaxHandshakesMethod {
    // Method to calculate maximum handshakes using combination formula n*(n-1)/2
    public static int calculateHandshakes(int n) {
        return (n * (n - 1)) / 2; // Compute number of unique pairs
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter number of students: "); // Ask for student count
        int numberOfStudents = scanner.nextInt(); // Store student count

        int handshakes = calculateHandshakes(numberOfStudents); // Compute handshakes via method
        System.out.println("Maximum number of handshakes: " + handshakes); // Print result

        scanner.close(); // Close the keyboard reader to free up memory
    }
}