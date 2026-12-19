package JavaControlFlows.Level2;

/*
3. Write a program to input marks and 3 subjects physics, chemistry and maths. Compute the percentage and then calculate the grade as per the following guidelines
Grade | Remarks | Marks
A  (Level 4, above agency-normalized standards)  80% and above
B  (Level 3, at agency-normalized standards)  70-79%
C  (Level 2, below, but approaching agency-normalized standards)  60-69%
D  (Level 1, well below agency-normalized standards)  50-59%
E  (Level 1- , too below agency-normalized standards)  40-49%
R  (Remedial standards) | 39% and below

Hint =>
a. Ensure the Output clearly shows the Average Mark as well as the Grade and Remarks

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class SubjectGradeCalculator {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter Physics marks: "); // Ask for Physics marks
        double physics = scanner.nextDouble(); // Save Physics marks

        System.out.print("Enter Chemistry marks: "); // Ask for Chemistry marks
        double chemistry = scanner.nextDouble(); // Save Chemistry marks

        System.out.print("Enter Maths marks: "); // Ask for Maths marks
        double maths = scanner.nextDouble(); // Save Maths marks

        double averageMark = (physics + chemistry + maths) / 3.0; // Calculate the average mark (same as percentage assuming each subject is out of 100)

        String grade; // Store the letter grade
        String remarks; // Store the matching remarks text

        if (averageMark >= 80) { // Check for Grade A
            grade = "A"; // Assign Grade A
            remarks = "Level 4, above agency-normalized standards"; // Assign Grade A remarks
        } else if (averageMark >= 70) { // Check for Grade B (70-79%)
            grade = "B"; // Assign Grade B
            remarks = "Level 3, at agency-normalized standards"; // Assign Grade B remarks
        } else if (averageMark >= 60) { // Check for Grade C (60-69%)
            grade = "C"; // Assign Grade C
            remarks = "Level 2, below, but approaching agency-normalized standards"; // Assign Grade C remarks
        } else if (averageMark >= 50) { // Check for Grade D (50-59%)
            grade = "D"; // Assign Grade D
            remarks = "Level 1, well below agency-normalized standards"; // Assign Grade D remarks
        } else if (averageMark >= 40) { // Check for Grade E (40-49%)
            grade = "E"; // Assign Grade E
            remarks = "Level 1-, too below agency-normalized standards"; // Assign Grade E remarks
        } else { // Handle 39% and below
            grade = "R"; // Assign Grade R
            remarks = "Remedial standards"; // Assign Grade R remarks
        }

        System.out.println("Average Mark: " + averageMark + "%"); // Display the average mark
        System.out.println("Grade: " + grade); // Display the grade
        System.out.println("Remarks: " + remarks); // Display the remarks

        scanner.close(); // Close the keyboard reader to free up memory
    }
}