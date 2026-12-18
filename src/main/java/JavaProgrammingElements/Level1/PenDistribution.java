package JavaProgrammingElements.Level1;

/*
[Swara Bhavsar]: Level 1 questions

Problem Description:
Write a program to distribute 14 pens equally among 3 students
and calculate the number of pens each student receives
and the remaining undistributed pens.

Time Complexity: O(1)
*/

// Create PenDistribution class to calculate equal distribution of pens
public class PenDistribution {
    public static void main(String[] args) {

        // Create an int variable totalPens and assign value 14
        int totalPens = 14;

        // Create an int variable totalStudents and assign value 3
        int totalStudents = 3;

        // Create an int variable pensPerStudent to calculate pens per student
        int pensPerStudent = totalPens / totalStudents;

        // Create an int variable remainingPens to calculate undistributed pens
        int remainingPens = totalPens % totalStudents;

        // Display the pens distributed per student and remaining pens
        System.out.println("The Pen Per Student is " + pensPerStudent +
                           " and the remaining pen not distributed is " + remainingPens);
    }
}
