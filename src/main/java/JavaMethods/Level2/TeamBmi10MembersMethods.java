package JavaMethods.Level2;

/*
10. An organization took up the exercise to find the Body Mass Index (BMI) of all the persons in
the team of 10 members. For this create a program to find the BMI and display the height,
weight, BMI and status of each individual

Hint =>
a. Take user input in double for the weight (in kg) of the person and height (in cm) for the
   person and store it in the corresponding 2D array of 10 rows and 3 columns. The
   First Column storing the weight, the second column storing the height in cm and the third
   column is the BMI
b. Create a Method to find the BMI of every person and populate the array. Use the formula
   BMI = weight / (height * height). Note unit is kg/m^2. For this convert cm to meter
c. Create a Method to determine the BMI status using the logic shown in the figure below.
   and return the array of all the persons BMI Status.

* Author: Swara Bhavsar
* Date: 21-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool to read keyboard input

// Main container for the program
public class TeamBmi10MembersMethods {
    private static final int TEAM_SIZE = 10; // Fixed team size of 10 members

    // Populates column 2 (BMI) of the 2D array using weight (col 0) and height in cm (col 1)
    public static void calculateAndPopulateBmi(double[][] teamData) {
        for (int i = 0; i < teamData.length; i++) { // Compute BMI for every member
            double weightKg = teamData[i][0]; // Weight in kg
            double heightMeters = teamData[i][1] / 100.0; // Convert height from cm to meters
            teamData[i][2] = weightKg / (heightMeters * heightMeters); // BMI = weight / height^2
        }
    }

    // Determines and returns the BMI status array for all members
    public static String[] determineBmiStatuses(double[][] teamData) {
        String[] statuses = new String[teamData.length]; // Array to hold each member's status
        for (int i = 0; i < teamData.length; i++) { // Classify each member's BMI
            double bmi = teamData[i][2]; // Read calculated BMI from column 2
            if (bmi <= 18.4) { // Underweight threshold
                statuses[i] = "Underweight"; // Assign Underweight
            } else if (bmi <= 24.9) { // Normal range (18.5 - 24.9)
                statuses[i] = "Normal"; // Assign Normal
            } else if (bmi <= 39.9) { // Overweight range (25.0 - 39.9)
                statuses[i] = "Overweight"; // Assign Overweight
            } else { // Obese (>= 40.0)
                statuses[i] = "Obese"; // Assign Obese
            }
        }
        return statuses; // Return array of statuses
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        double[][] teamData = new double[TEAM_SIZE][3]; // Col 0: weight (kg), Col 1: height (cm), Col 2: BMI

        for (int i = 0; i < TEAM_SIZE; i++) { // Collect positive weight and height for all 10 members
            double weight; // Temporary variable for weight validation
            do { // Repeat until positive weight is supplied
                System.out.print("Enter weight (kg) for member " + (i + 1) + ": "); // Prompt for weight
                weight = scanner.nextDouble(); // Read weight
                if (weight <= 0) { // Reject non-positive values
                    System.out.println("Weight must be a positive value. Please try again."); // Inform user
                }
            } while (weight <= 0); // Loop if invalid

            double heightCm; // Temporary variable for height validation
            do { // Repeat until positive height is supplied
                System.out.print("Enter height (cm) for member " + (i + 1) + ": "); // Prompt for height
                heightCm = scanner.nextDouble(); // Read height
                if (heightCm <= 0) { // Reject non-positive values
                    System.out.println("Height must be a positive value. Please try again."); // Inform user
                }
            } while (heightCm <= 0); // Loop if invalid

            teamData[i][0] = weight; // Save weight in column 0
            teamData[i][1] = heightCm; // Save height in cm in column 1
        }

        calculateAndPopulateBmi(teamData); // Populate BMI column for all members
        String[] statuses = determineBmiStatuses(teamData); // Compute BMI status array

        System.out.println("\n--- Team BMI Report (10 Members) ---"); // Print report header
        for (int i = 0; i < TEAM_SIZE; i++) { // Display each member's height, weight, BMI, and status
            System.out.printf("Member %2d | Height: %6.2f cm | Weight: %6.2f kg | BMI: %5.2f | Status: %s%n",
                    (i + 1), teamData[i][1], teamData[i][0], teamData[i][2], statuses[i]); // Print formatted row
        }

        scanner.close(); // Close Scanner to free up memory
    }
}