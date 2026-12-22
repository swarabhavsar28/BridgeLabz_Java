package JavaString.Level3;

/*
1. An organization took up the exercise to find the Body Mass Index (BMI) of all the persons in
a team of 10 members. Create a program to find the BMI and display the height, weight, BMI,
and status of each individual.

Hint =>
a. Take user input for weight (kg) and height (cm) and store it in a 2D array of 10 rows
   (column 0 = weight, column 1 = height in cm).
b. Create a method to find the BMI and status given height and weight, returning a 2D String
   array using BMI = weight / (heightMeters * heightMeters).
c. Create a method that takes the 2D array of height and weight, calls the BMI/status logic,
   and stores [heightCm, weightKg, bmi, status] in a 2D String array.
d. Create a method to display the 2D String array in a tabular format.
e. In main(), take user inputs, call the methods, and display the result.

Explanation =>
Reads weight (kg) and height (cm) for 10 team members into a 10x2 double array, computes
BMI in kg/m^2 and status categories (Underweight, Normal, Overweight, Obese), builds a
10x4 String report table, and prints all records in an aligned table.

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for 10-member team BMI calculation and tabular reporting
public class TeamBmiReportTable {
    private static final int TEAM_SIZE = 10; // Fixed number of team members

    // b. Compute BMI and status for a single person's weight (kg) and height (cm) -> [bmi, status]
    public static String[] calculateBmiAndStatus(double weightKg, double heightCm) {
        if (heightCm <= 0.0) { // Guard against non-positive height
            return new String[]{"N/A", "Invalid Height"}; // Return fallback values
        }
        double heightMeters = heightCm / 100.0; // Convert cm to meters
        double bmi = weightKg / (heightMeters * heightMeters); // BMI = kg / m^2

        String status; // BMI category label
        if (bmi <= 18.4) { // <= 18.4
            status = "Underweight"; // Underweight category
        } else if (bmi <= 24.9) { // 18.5 - 24.9
            status = "Normal"; // Normal category
        } else if (bmi <= 39.9) { // 25.0 - 39.9
            status = "Overweight"; // Overweight category
        } else { // >= 40.0
            status = "Obese"; // Obese category
        }

        return new String[]{String.format("%.2f", bmi), status}; // Return formatted BMI and status
    }

    // c. Build a 2D String array of [heightCm, weightKg, bmi, status] from 2D [weightKg, heightCm] input
    public static String[][] buildBmiReportTable(double[][] weightHeightData) {
        String[][] report = new String[weightHeightData.length][4]; // Rows = members, Cols = 4 fields

        for (int i = 0; i < weightHeightData.length; i++) { // Process each member
            double weightKg = weightHeightData[i][0]; // Column 0: weight (kg)
            double heightCm = weightHeightData[i][1]; // Column 1: height (cm)

            String[] bmiAndStatus = calculateBmiAndStatus(weightKg, heightCm); // Compute BMI & status
            report[i][0] = String.format("%.2f", heightCm); // Height (cm)
            report[i][1] = String.format("%.2f", weightKg); // Weight (kg)
            report[i][2] = bmiAndStatus[0]; // BMI
            report[i][3] = bmiAndStatus[1]; // Status
        }

        return report; // Return 2D String report array
    }

    // d. Display the 2D String array in a tabular format
    public static void displayBmiTable(String[][] report) {
        System.out.println("\nMember | Height (cm) | Weight (kg) |   BMI   | Status"); // Table header
        System.out.println("-------+-------------+-------------+---------+-------------"); // Header divider

        for (int i = 0; i < report.length; i++) { // Print each member row
            System.out.printf("%6d | %11s | %11s | %7s | %-11s%n",
                    (i + 1), report[i][0], report[i][1], report[i][2], report[i][3]); // Aligned row
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard
        double[][] weightHeightData = new double[TEAM_SIZE][2]; // [member][0=weightKg, 1=heightCm]

        for (int i = 0; i < TEAM_SIZE; i++) { // Collect inputs for all 10 team members
            System.out.print("Member " + (i + 1) + " - enter weight (kg): "); // Prompt weight
            weightHeightData[i][0] = scanner.nextDouble(); // Store weight

            System.out.print("Member " + (i + 1) + " - enter height (cm): "); // Prompt height
            weightHeightData[i][1] = scanner.nextDouble(); // Store height
        }

        String[][] bmiReport = buildBmiReportTable(weightHeightData); // Compute BMI report table
        displayBmiTable(bmiReport); // Display tabular report

        scanner.close(); // Close Scanner to free memory
    }
}
