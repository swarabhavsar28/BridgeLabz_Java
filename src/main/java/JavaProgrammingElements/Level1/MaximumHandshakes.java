package JavaProgrammingElements.Level1;

/*
Problem 16: Write a program to calculate the maximum number
of possible handshakes among N students, assuming every
student shakes hands with every other student exactly once.

Hint =>
1. Create a Scanner object to take user input.
2. Read the number of students.
3. Create a variable pairSize and assign 2.
4. Calculate maximumHandshakes using the formula
   (numberOfStudents * (numberOfStudents - 1)) / pairSize.
5. Display the maximum number of possible handshakes.

* Author: Swara Bhavsar
* Date: 18.12.2026
*/

import java.util.Scanner;

// Create MaximumHandshakes class to calculate maximum possible handshakes
public class MaximumHandshakes {
    public static void main(String[] args) {

        // Create Scanner object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create an int variable numberOfStudents to store user input
        int numberOfStudents;

        // Create an int variable pairSize to represent students per handshake
        int pairSize = 2;

        // Take number of students as user input
        System.out.print("Enter the number of students: ");
        numberOfStudents = input.nextInt();

        // Create a long variable maximumHandshakes to calculate possible handshakes
        long maximumHandshakes = (long) numberOfStudents *
                                 (numberOfStudents - 1) / pairSize;

        // Display the maximum number of possible handshakes
        System.out.println("The maximum number of possible handshakes among " +
                           numberOfStudents + " students is " + maximumHandshakes);

        // Close the Scanner object
        input.close();
    }
}