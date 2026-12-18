package JavaProgrammingElements.Level1;

/*
[Swara Bhavsar]: Level 1 questions

Problem Description:
Write a program to calculate Harry's age if his birth year
is 2000 and the current year is 2024.

Time Complexity: O(1)
*/

// Create AgeCalculation class to calculate Harry's age
public class AgeCalculation {
    public static void main(String[] args) {

        // Create a String variable name and assign value Harry
        String name = "Harry";

        // Create an int variable birthYear and assign value 2000
        int birthYear = 2000;

        // Create an int variable currentYear and assign value 2024
        int currentYear = 2024;

        // Create an int variable age to calculate Harry's age
        int age = currentYear - birthYear;

        // Display Harry's age
        System.out.println(name + "'s age in " + currentYear + " is " + age);
    }
}
