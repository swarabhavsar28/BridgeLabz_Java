package objectOrientedProgrammingFundamentals.JavaClassAndObject.Level2;

/*
Level 2 - 1. Program to Simulate Student Report
Create a Student class with attributes name, rollNumber, and marks. Add methods to calculate the
grade based on marks and display the student's details and grade.

Hint =>
Validate marks (0..100), derive grade in calculateGrade(), and print summary in displayReport().

Explanation =>
Encapsulates student academic attributes, computes letter grades cleanly, and prints the report.

* Author: Swara Bhavsar
* Date: 24-12-2026
*/
// Main container for Student Report simulation
public class StudentReportDemo {
    // Encapsulated Student model
    static class Student {
        private String name; // Student name
        private int rollNumber; // Roll number
        private double marks; // Percentage/marks (0..100)

        public Student(String name, int rollNumber, double marks) {
            this.name = name; // Assign name
            this.rollNumber = rollNumber; // Assign rollNumber
            setMarks(marks); // Validate marks
        }

        public String getName() { return name; } // Read name
        public void setName(String name) { this.name = name; } // Update name
        public int getRollNumber() { return rollNumber; } // Read rollNumber
        public void setRollNumber(int rollNumber) { this.rollNumber = rollNumber; } // Update rollNumber
        public double getMarks() { return marks; } // Read marks

        public void setMarks(double marks) {
            if (marks < 0.0 || marks > 100.0) { // Bounds guard
                throw new IllegalArgumentException("Marks must be between 0 and 100."); // Guard error
            }
            this.marks = marks; // Assign marks
        }

        public String calculateGrade() {
            if (marks >= 90.0) return "A+"; // Distinction
            if (marks >= 80.0) return "A"; // High merit
            if (marks >= 70.0) return "B"; // Good
            if (marks >= 60.0) return "C"; // Satisfactory
            if (marks >= 40.0) return "D"; // Pass
            return "F"; // Fail
        }

        public void displayReport() {
            System.out.println("Roll Number: " + rollNumber); // Print roll number
            System.out.println("Name       : " + name); // Print name
            System.out.printf("Marks      : %.2f%n", marks); // Print marks
            System.out.println("Grade      : " + calculateGrade()); // Print computed grade
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Student student = new Student("Diya Kulkarni", 24, 88.5); // Create student record
        student.displayReport(); // Display report
    }
}
