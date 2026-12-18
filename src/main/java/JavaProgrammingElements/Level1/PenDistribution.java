package JavaProgrammingElements.Level1;

/*
Problem 5: Write a program to distribute 14 pens equally
among 3 students and calculate the remaining pens.

Hint =>
1. Create variables totalPens and totalStudents.
2. Calculate pensPerStudent using the division operator (/).
3. Calculate remainingPens using the modulus operator (%).
4. Display the pens distributed per student and remaining pens.

* Author: Swara Bhavsar
* Date: 18.12.2026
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
