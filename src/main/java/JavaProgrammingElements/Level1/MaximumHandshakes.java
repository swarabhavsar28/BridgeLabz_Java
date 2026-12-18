package JavaProgrammingElements.Level1;

/*
[Swara Bhavsar]: Level 1 questions

Problem Description:
Write a program to take the number of students as user input
and calculate the maximum number of possible handshakes
assuming each student shakes hands with every other student once.

Time Complexity: O(1)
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