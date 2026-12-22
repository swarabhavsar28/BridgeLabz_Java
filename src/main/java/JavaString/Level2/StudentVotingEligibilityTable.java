package JavaString.Level2;

/*
8. Write a program to take user input for the age of students in a class (default 10) and
check whether each student can vote depending on age >= 18.

Hint =>
a. Create a method to generate random 2-digit ages for n students and return a 1D int array.
b. Create a method that takes the age array and returns a 2D String array of [age, canVote]
   after validating negative ages (cannot vote) and checking age >= 18.
c. Create a method to display the 2D String array in a tabular format.
d. In main(), take input, call the methods, and display the result.

Explanation =>
Reads the student count (defaulting to 10 if non-positive), generates random 2-digit ages
(10..99), validates and maps voting eligibility into a 2D String array, and prints a formatted
voting-eligibility table.

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for student voting eligibility evaluation
public class StudentVotingEligibilityTable {
    private static final int DEFAULT_STUDENTS = 10; // Default class size

    // Generate random 2-digit ages [10..99] for n students
    public static int[] generateRandomAges(int studentCount) {
        int[] ages = new int[studentCount]; // Allocate ages array
        for (int i = 0; i < studentCount; i++) { // Populate each student's age
            ages[i] = (int) (Math.random() * 90) + 10; // 2-digit age [10, 99]
        }
        return ages; // Return generated ages
    }

    // Build a 2D String array of [age, canVoteBooleanString] with negative-age validation
    public static String[][] evaluateVotingEligibility(int[] ages) {
        String[][] eligibility = new String[ages.length][2]; // Rows = students, Cols = [age, canVote]
        for (int i = 0; i < ages.length; i++) { // Evaluate each student
            int age = ages[i]; // Current age
            boolean canVote; // Eligibility flag
            if (age < 0) { // Invalid negative age guard
                canVote = false; // Negative age cannot vote
            } else { // Valid age check
                canVote = age >= 18; // Eligible if 18 or older
            }
            eligibility[i][0] = String.valueOf(age); // Store age as String
            eligibility[i][1] = String.valueOf(canVote); // Store "true" or "false"
        }
        return eligibility; // Return 2D eligibility table
    }

    // Display the 2D String array in a tabular format
    public static void displayEligibilityTable(String[][] eligibility) {
        System.out.println("\nStudent | Age | Can Vote"); // Table header
        System.out.println("--------+-----+---------"); // Header divider
        for (int i = 0; i < eligibility.length; i++) { // Print each row
            System.out.printf("%7d | %3s | %8s%n", (i + 1), eligibility[i][0], eligibility[i][1]); // Aligned row
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter number of students (press 0 or negative for default 10): "); // Prompt count
        int inputCount = scanner.nextInt(); // Read student count
        int studentCount = (inputCount > 0) ? inputCount : DEFAULT_STUDENTS; // Apply default if needed

        int[] ages = generateRandomAges(studentCount); // Generate 2-digit ages
        String[][] eligibilityTable = evaluateVotingEligibility(ages); // Evaluate eligibility
        displayEligibilityTable(eligibilityTable); // Display formatted table

        scanner.close(); // Close Scanner to free memory
    }
}
