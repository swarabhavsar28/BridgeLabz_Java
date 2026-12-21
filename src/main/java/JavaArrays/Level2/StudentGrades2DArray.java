package JavaArrays.Level2;

/*
9. Rewrite the above program to store the marks of the students in physics, chemistry, and
maths in a 2D array and then compute the percentage and grade

Hint =>
a. All the steps are the same as the problem 8 except the marks are stored in a 2D array
b. Use the 2D array to calculate the percentages, and grades of the students

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class StudentGrades2DArray {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter the number of students: "); // Ask for total students
        int count = scanner.nextInt(); // Store the number of students

        if (count <= 0) { // Reject non-positive student counts
            System.out.println("Please enter a positive number of students."); // Inform the user
            scanner.close(); // Close the keyboard reader before exiting
            return; // Stop the program early
        }

        double[][] marks = new double[count][3]; // Column 0: Physics, Column 1: Chemistry, Column 2: Maths
        double[] percentages = new double[count]; // Store calculated percentage for each student
        char[] grades = new char[count]; // Store letter grade for each student
        String[] remarks = new String[count]; // Store grading remarks for each student

        for (int i = 0; i < count; i++) { // Collect marks for all 3 subjects per student
            System.out.print("Enter Physics marks for student " + (i + 1) + ": "); // Prompt for Physics
            double phy = scanner.nextDouble(); // Read Physics marks

            System.out.print("Enter Chemistry marks for student " + (i + 1) + ": "); // Prompt for Chemistry
            double chem = scanner.nextDouble(); // Read Chemistry marks

            System.out.print("Enter Maths marks for student " + (i + 1) + ": "); // Prompt for Maths
            double math = scanner.nextDouble(); // Read Maths marks

            if (phy < 0 || chem < 0 || math < 0) { // Reject negative subject marks
                System.out.println("Marks cannot be negative. Please enter positive values again."); // Ask for re-entry
                i--; // Decrement index so this student's input is repeated
                continue; // Skip storing invalid marks
            }

            marks[i][0] = phy; // Store Physics in column 0
            marks[i][1] = chem; // Store Chemistry in column 1
            marks[i][2] = math; // Store Maths in column 2
        }

        for (int i = 0; i < count; i++) { // Compute percentage, grade, and remarks from the 2D array
            double total = marks[i][0] + marks[i][1] + marks[i][2]; // Sum marks across all 3 subjects
            double percentage = total / 3.0; // Compute percentage assuming 100 marks per subject
            percentages[i] = percentage; // Store percentage in array

            if (percentage >= 80) { // Grade A threshold
                grades[i] = 'A'; // Assign grade A
                remarks[i] = "Level 4, above agency-normalized standards"; // Assign remarks
            } else if (percentage >= 70) { // Grade B threshold
                grades[i] = 'B'; // Assign grade B
                remarks[i] = "Level 3, at agency-normalized standards"; // Assign remarks
            } else if (percentage >= 60) { // Grade C threshold
                grades[i] = 'C'; // Assign grade C
                remarks[i] = "Level 2, below, but approaching agency-normalized standards"; // Assign remarks
            } else if (percentage >= 50) { // Grade D threshold
                grades[i] = 'D'; // Assign grade D
                remarks[i] = "Level 1, well below agency-normalized standards"; // Assign remarks
            } else if (percentage >= 40) { // Grade E threshold
                grades[i] = 'E'; // Assign grade E
                remarks[i] = "Level 1- , too below agency-normalized standards"; // Assign remarks
            } else { // Remedial threshold (39% and below)
                grades[i] = 'R'; // Assign grade R
                remarks[i] = "Remedial standards"; // Assign remarks
            }
        }

        System.out.println("\n--- Student Grade Report (2D Array) ---"); // Print report heading
        for (int i = 0; i < count; i++) { // Display marks, percentage, grade, and remarks
            System.out.printf("Student %d | Physics: %.2f | Chemistry: %.2f | Maths: %.2f | Percentage: %.2f%% | Grade: %c (%s)%n",
                    (i + 1), marks[i][0], marks[i][1], marks[i][2], percentages[i], grades[i], remarks[i]); // Print formatted row
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
