package JavaMethods.Level2;

/*
7. Write a program to take user input for the age of all 10 students in a class and check whether the student can vote depending on his/her age is greater or equal to 18.

Hint =>
1. Create a class public class StudentVoteChecker and define a method public boolean canStudentVote(int age) which takes in age as a parameter and returns true or false
2. Inside the method firstly validate the age for a negative number, if a negative return is false cannot vote. For valid age check for age is 18 or above return true; else return false;
3. In the main function define an array of 10 integer elements, loop through the array by take user input for the student's age, call canStudentVote() and display the result

* Author: Swara Bhavsar
* Date: 21-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for checking student voting eligibility
public class StudentVoteChecker {
    // Validates age and returns true if the student is 18 or older
    public boolean canStudentVote(int age) {
        if (age < 0) { // Reject negative ages as invalid
            return false; // Negative age cannot vote
        }
        return age >= 18; // Eligible if 18 or above, otherwise false
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard
        StudentVoteChecker voteChecker = new StudentVoteChecker(); // Instantiate to call non-static method

        int[] studentAges = new int[10]; // Array to store ages of 10 students

        for (int i = 0; i < studentAges.length; i++) { // Collect age for each student
            System.out.print("Enter age for student " + (i + 1) + ": "); // Prompt for student age
            studentAges[i] = scanner.nextInt(); // Store age in the array
        }

        System.out.println("\n--- Voting Eligibility Results ---"); // Print report heading
        for (int i = 0; i < studentAges.length; i++) { // Evaluate and display each student's eligibility
            int age = studentAges[i]; // Read stored age
            boolean eligible = voteChecker.canStudentVote(age); // Check eligibility using helper method

            if (age < 0) { // Handle invalid negative age clearly
                System.out.println("Student " + (i + 1) + " (Age: " + age + ") -> Invalid age, cannot vote."); // Report invalid input
            } else if (eligible) { // Eligible voter
                System.out.println("Student " + (i + 1) + " (Age: " + age + ") -> Can vote."); // Report eligible status
            } else { // Underage voter
                System.out.println("Student " + (i + 1) + " (Age: " + age + ") -> Cannot vote."); // Report ineligible status
            }
        }

        scanner.close(); // Close Scanner to free up memory
    }
}