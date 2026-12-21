package JavaArrays.Level2;

/*
6. An organization took up an exercise to find the Body Mass Index (BMI) of all the persons in
the team. For this create a program to find the BMI and display the height, weight, BMI and
status of each individual

Hint =>
a. Take input for a number of persons
b. Create arrays to store the weight, height, BMI, and weight status of the persons
c. Take input for the weight and height of the persons
d. Calculate the BMI of all the persons and store them in an array and also find the weight
status of the persons
e. Display the height, weight, BMI, and weight status of each person
f. Use the table to determine the weight status of the person

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class TeamBmiCalculator {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter the number of persons: "); // Ask for the team size
        int count = scanner.nextInt(); // Store the number of persons

        if (count <= 0) { // Guard against non-positive team sizes
            System.out.println("Please enter a positive number of persons."); // Inform the user
            scanner.close(); // Close the keyboard reader before exiting
            return; // Stop the program early
        }

        double[] weights = new double[count]; // Store weight (in kg) for each person
        double[] heights = new double[count]; // Store height (in meters) for each person
        double[] bmis = new double[count]; // Store calculated BMI for each person
        String[] statuses = new String[count]; // Store weight status category for each person

        for (int i = 0; i < count; i++) { // Collect weight and height for each person
            System.out.print("Enter weight (kg) for person " + (i + 1) + ": "); // Prompt for weight
            weights[i] = scanner.nextDouble(); // Save weight in the array

            System.out.print("Enter height (meters) for person " + (i + 1) + ": "); // Prompt for height
            heights[i] = scanner.nextDouble(); // Save height in the array
        }

        for (int i = 0; i < count; i++) { // Calculate BMI and determine status for each person
            if (heights[i] <= 0) { // Avoid division by zero or negative height
                bmis[i] = 0.0; // Fallback BMI value
                statuses[i] = "Invalid Height"; // Mark status as invalid
                continue; // Move to the next person
            }

            double bmi = weights[i] / (heights[i] * heights[i]); // Compute BMI using weight / height^2
            bmis[i] = bmi; // Store BMI in the array

            if (bmi <= 18.4) { // Check Underweight threshold
                statuses[i] = "Underweight"; // Assign Underweight status
            } else if (bmi <= 24.9) { // Check Normal range (18.5 - 24.9)
                statuses[i] = "Normal"; // Assign Normal status
            } else if (bmi <= 39.9) { // Check Overweight range (25.0 - 39.9)
                statuses[i] = "Overweight"; // Assign Overweight status
            } else { // Handle BMI >= 40.0
                statuses[i] = "Obese"; // Assign Obese status
            }
        }

        System.out.println("\n--- Team BMI Report ---"); // Print report header
        for (int i = 0; i < count; i++) { // Display each person's details
            System.out.printf("Person %d | Height: %.2f m | Weight: %.2f kg | BMI: %.2f | Status: %s%n",
                    (i + 1), heights[i], weights[i], bmis[i], statuses[i]); // Format and print the row
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}