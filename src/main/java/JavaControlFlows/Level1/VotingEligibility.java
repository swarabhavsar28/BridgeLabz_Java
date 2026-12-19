package JavaControlFlows.Level1;

/*
5. Write a program to check whether a person can vote, depending on whether his/her age is greater than or equal to 18.
Hint => 
1. Get integer input from the user and store it in the age variable.
2. If the person is 18 or older, print "The person can vote." Otherwise, print "The person cannot vote." 
I/P => age
O/P => If the person's age is greater or equal to 18 then the output is 
The person's age is ___ and can vote.
Otherwise 
The person's age is ___ and cannot vote.

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class VotingEligibility {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter age: "); // Ask the user to type their age
        int age = scanner.nextInt(); // Save the age entered by the user

        if (age >= 18) { // Check if the person is 18 years old or older
            System.out.println("The person's age is " + age + " and can vote."); // Print that they are eligible to vote
        } else { // Run this part if the person is under 18
            System.out.println("The person's age is " + age + " and cannot vote."); // Print that they are not eligible yet
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
