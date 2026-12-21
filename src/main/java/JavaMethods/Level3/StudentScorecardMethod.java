package JavaMethods.Level3;

/*
12. Create a program to take input marks of students in 3 subjects physics, chemistry, and
maths. Compute the total, average, and the percentage score, and assign grades using the
grading scale (A: >=80%, B: 70-79%, C: 60-69%, D: 50-59%, E: 40-49%, R: <=39%).

Hint =>
a. Take input for the number of students.
b. Write a method to generate random 2-digit scores for Physics, Chemistry, and Math (PCM)
   for all students and return a 2D array.
c. Write a method to calculate total, average, and percentage for each student, rounded to
   2 decimal places using Math.round(), and return a 2D array.
d. Write a method to display the scorecard of all students with PCM scores, total, average,
   percentage, grade, and remarks in a tabular format using "\t".

Explanation =>
Reads the student count, generates 2-digit PCM scores (10..99) in a [students][3] array,
computes total, average, and percentage rounded to 2 decimal places using Math.round(),
maps percentage to grade and remarks, and prints a tab-aligned scorecard table.

* Author: Swara Bhavsar
* Date: 21-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for student PCM scorecard generation and grading
public class StudentScorecardMethod {
    // Generates random 2-digit PCM marks [10..99] for each student: [student][0=P, 1=C, 2=M]
    public static int[][] generatePcmScores(int studentCount) {
        int[][] scores = new int[studentCount][3]; // 3 subjects per student
        for (int i = 0; i < studentCount; i++) { // Loop through students
            for (int j = 0; j < 3; j++) { // Loop through P, C, M
                scores[i][j] = (int) (Math.random() * 90) + 10; // Random 2-digit score
            }
        }
        return scores; // Return 2D PCM score matrix
    }

    // Rounds a double value to 2 decimal places using Math.round()
    private static double roundToTwoDecimals(double value) {
        return Math.round(value * 100.0) / 100.0; // Shift, round, shift back
    }

    // Calculates total, average, and percentage for each student: [student][0=Total, 1=Avg, 2=Pct]
    public static double[][] calculateTotalsAndPercentages(int[][] pcmScores) {
        int studentCount = pcmScores.length; // Number of students
        double[][] metrics = new double[studentCount][3]; // Store total, average, percentage

        for (int i = 0; i < studentCount; i++) { // Compute metrics per student
            int total = pcmScores[i][0] + pcmScores[i][1] + pcmScores[i][2]; // Sum of 3 subjects (max 300)
            double average = roundToTwoDecimals(total / 3.0); // Mean rounded to 2 decimals
            double percentage = roundToTwoDecimals((total / 300.0) * 100.0); // Percentage rounded to 2 decimals

            metrics[i][0] = total; // Store total
            metrics[i][1] = average; // Store average
            metrics[i][2] = percentage; // Store percentage
        }
        return metrics; // Return computed metrics array
    }

    // Determines grade letter based on percentage
    public static String getGrade(double percentage) {
        if (percentage >= 80.0) { // 80% and above
            return "A"; // Grade A
        } else if (percentage >= 70.0) { // 70-79%
            return "B"; // Grade B
        } else if (percentage >= 60.0) { // 60-69%
            return "C"; // Grade C
        } else if (percentage >= 50.0) { // 50-59%
            return "D"; // Grade D
        } else if (percentage >= 40.0) { // 40-49%
            return "E"; // Grade E
        } else { // 39% and below
            return "R"; // Grade R
        }
    }

    // Returns agency-normalized remarks corresponding to the grade
    public static String getRemarks(String grade) {
        switch (grade) { // Match grade to remark text
            case "A":
                return "Level 4, above agency-normalized standards"; // A remark
            case "B":
                return "Level 3, at agency-normalized standards"; // B remark
            case "C":
                return "Level 2, below, but approaching agency-normalized standards"; // C remark
            case "D":
                return "Level 1, well below agency-normalized standards"; // D remark
            case "E":
                return "Level 1-, too below agency-normalized standards"; // E remark
            default:
                return "Remedial standards"; // R remark
        }
    }

    // Displays all students' scorecards in a tabular format using "\t"
    public static void displayScorecard(int[][] pcmScores, double[][] metrics) {
        System.out.println("\nStudent\tPhysics\tChem\tMath\tTotal\tAverage\tPercent\tGrade\tRemarks"); // Header row
        System.out.println("----------------------------------------------------------------------------------------------------"); // Divider

        for (int i = 0; i < pcmScores.length; i++) { // Print each student's scorecard row
            int physics = pcmScores[i][0]; // Physics mark
            int chemistry = pcmScores[i][1]; // Chemistry mark
            int maths = pcmScores[i][2]; // Maths mark

            double total = metrics[i][0]; // Total score
            double average = metrics[i][1]; // Average score
            double percentage = metrics[i][2]; // Percentage score

            String grade = getGrade(percentage); // Resolve grade
            String remarks = getRemarks(grade); // Resolve remarks

            System.out.printf("%d\t%d\t%d\t%d\t%.0f\t%.2f\t%.2f%%\t%s\t%s%n",
                    (i + 1), physics, chemistry, maths, total, average, percentage, grade, remarks); // Tab-separated row
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter the number of students: "); // Prompt for student count
        int studentCount = scanner.nextInt(); // Read student count

        if (studentCount <= 0) { // Validate positive count
            System.out.println("Number of students must be greater than 0."); // Report invalid input
            scanner.close(); // Close Scanner before exiting
            return; // Stop early
        }

        int[][] pcmScores = generatePcmScores(studentCount); // Generate 2-digit PCM scores
        double[][] metrics = calculateTotalsAndPercentages(pcmScores); // Compute total, average, percentage
        displayScorecard(pcmScores, metrics); // Print formatted scorecard

        scanner.close(); // Close Scanner to free memory
    }
}
