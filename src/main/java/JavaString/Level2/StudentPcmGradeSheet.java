package JavaString.Level2;

/*
10. Create a program to take input marks of students in 3 subjects (physics, chemistry, and
maths), compute the percentage, calculate grades using the reference scale, and display a
tabular scorecard.

Hint =>
a. Write a method to generate random 2-digit scores for PCM and return a 2D array.
b. Write a method to calculate total, average, and percentage rounded to 2 decimal places
   using Math.round(), returning a 2D array.
c. Write a method to calculate the grade based on percentage and return a 2D array of grades.
d. Write a method to display the scorecard with scores, total, average, percentage, and grade
   in a tabular format.

Explanation =>
Reads the number of students, generates 2-digit PCM marks in a 2D int array, calculates
total, average, and percentage rounded to 2 decimals with Math.round(), maps percentages
into a 2D String grade/remarks array, and prints a formatted scorecard table.

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for PCM marks generation, metric rounding, grading, and scorecard display
public class StudentPcmGradeSheet {
    // a. Generate random 2-digit PCM scores [10..99] -> [student][0=P, 1=C, 2=M]
    public static int[][] generatePcmScores(int studentCount) {
        int[][] scores = new int[studentCount][3]; // Allocate score table
        for (int i = 0; i < studentCount; i++) { // Iterate students
            for (int j = 0; j < 3; j++) { // Iterate P, C, M
                scores[i][j] = (int) (Math.random() * 90) + 10; // Random 2-digit mark
            }
        }
        return scores; // Return 2D PCM array
    }

    // Helper to round a double to 2 decimal places using Math.round()
    private static double roundTwoDecimals(double value) {
        return Math.round(value * 100.0) / 100.0; // Shift, round, unshift
    }

    // b. Calculate total, average, and percentage rounded to 2 decimals -> [student][0=Total, 1=Avg, 2=Pct]
    public static double[][] calculateMetrics(int[][] pcmScores) {
        double[][] metrics = new double[pcmScores.length][3]; // Allocate metrics table
        for (int i = 0; i < pcmScores.length; i++) { // Compute per student
            int total = pcmScores[i][0] + pcmScores[i][1] + pcmScores[i][2]; // Sum of 3 subjects
            double average = roundTwoDecimals(total / 3.0); // Mean rounded to 2 decimals
            double percentage = roundTwoDecimals((total / 300.0) * 100.0); // Percentage rounded to 2 decimals

            metrics[i][0] = total; // Store total
            metrics[i][1] = average; // Store average
            metrics[i][2] = percentage; // Store percentage
        }
        return metrics; // Return 2D metrics array
    }

    // c. Calculate grades and remarks from percentage -> 2D String array: [student][0=Grade, 1=Remarks]
    public static String[][] calculateGrades(double[][] metrics) {
        String[][] grades = new String[metrics.length][2]; // Allocate grade table
        for (int i = 0; i < metrics.length; i++) { // Map each student's percentage
            double pct = metrics[i][2]; // Percentage score
            if (pct >= 80.0) { // 80% and above
                grades[i][0] = "A"; // Grade A
                grades[i][1] = "Level 4, above agency-normalized standards"; // A remark
            } else if (pct >= 70.0) { // 70-79%
                grades[i][0] = "B"; // Grade B
                grades[i][1] = "Level 3, at agency-normalized standards"; // B remark
            } else if (pct >= 60.0) { // 60-69%
                grades[i][0] = "C"; // Grade C
                grades[i][1] = "Level 2, below, but approaching agency-normalized standards"; // C remark
            } else if (pct >= 50.0) { // 50-59%
                grades[i][0] = "D"; // Grade D
                grades[i][1] = "Level 1, well below agency-normalized standards"; // D remark
            } else if (pct >= 40.0) { // 40-49%
                grades[i][0] = "E"; // Grade E
                grades[i][1] = "Level 1-, too below agency-normalized standards"; // E remark
            } else { // 39% and below
                grades[i][0] = "R"; // Grade R
                grades[i][1] = "Remedial standards"; // R remark
            }
        }
        return grades; // Return 2D grade table
    }

    // d. Display the scorecard in a tabular format
    public static void displayScorecard(int[][] pcmScores, double[][] metrics, String[][] grades) {
        System.out.println("\nStudent | Physics | Chem | Math | Total | Average | Percent | Grade | Remarks"); // Header
        System.out.println("--------+---------+------+------+-------+---------+---------+-------+--------------------------------------------------------"); // Divider

        for (int i = 0; i < pcmScores.length; i++) { // Print each student row
            System.out.printf("%7d | %7d | %4d | %4d | %5.0f | %7.2f | %6.2f%% | %5s | %s%n",
                    (i + 1),
                    pcmScores[i][0],
                    pcmScores[i][1],
                    pcmScores[i][2],
                    metrics[i][0],
                    metrics[i][1],
                    metrics[i][2],
                    grades[i][0],
                    grades[i][1]); // Aligned scorecard row
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter the number of students: "); // Prompt student count
        int studentCount = scanner.nextInt(); // Read student count

        if (studentCount <= 0) { // Validate positive count
            System.out.println("Number of students must be greater than 0."); // Report error
            scanner.close(); // Close Scanner before exiting
            return; // Stop early
        }

        int[][] pcmScores = generatePcmScores(studentCount); // Generate random PCM marks
        double[][] metrics = calculateMetrics(pcmScores); // Compute total, average, percentage
        String[][] grades = calculateGrades(metrics); // Map percentages to grades
        displayScorecard(pcmScores, metrics, grades); // Display formatted scorecard

        scanner.close(); // Close Scanner to free memory
    }
}
