package JavaProgrammingElements.Level1;

/*
Problem 2: Write a program to calculate Sam's average percentage
marks in Mathematics, Physics and Chemistry.

Hint =>
1. Create variables to store Sam's marks in all three subjects.
2. Calculate the total marks obtained and maximum possible marks.
3. Calculate the average percentage using the total marks.
4. Display Sam's average percentage marks.

* Author: Swara Bhavsar
* Date: 18.12.2026
*/

// Create AverageMarks class to calculate average PCM marks
public class AverageMarks {
    public static void main(String[] args) {

        // Create a String variable name and assign value Sam
        String name = "Sam";

        // Create int variables to store marks obtained in PCM
        int mathsMarks = 94;
        int physicsMarks = 95;
        int chemistryMarks = 96;

        // Create an int variable maximumMarks to store maximum marks per subject
        int maximumMarks = 100;

        // Create an int variable totalSubjects to store number of subjects
        int totalSubjects = 3;

        // Create an int variable totalMarks to calculate total marks obtained
        int totalMarks = mathsMarks + physicsMarks + chemistryMarks;

        // Create an int variable totalMaximumMarks to calculate maximum total marks
        int totalMaximumMarks = maximumMarks * totalSubjects;

        // Create a double variable averagePercentMarks to calculate average percentage
        double averagePercentMarks = (double) totalMarks / totalMaximumMarks * 100;

        // Display Sam's average percentage marks
        System.out.println(name + "'s average mark in PCM is " + averagePercentMarks + "%");
    }
}
