package JavaArrays.Level2;

/*
7. Rewrite the above program using multi-dimensional array to store height, weight, and BMI in 2D array for all the persons
Hint =>
1. Take input for a number of persons
2. Create a multi-dimensional array to store weight, height and BMI. Also create an to store the weight status of the persons
       double[][] personData = new double[number][3];
       String[] weightStatus = new String[number];
1. Take input for weight and height of the persons and for negative values, ask the user to enter positive values
2. Calculate BMI of all the persons and store them in the personData array and also find the weight status and put them in the weightStatus array
3. Display the height, weight, BMI and status of each person

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class TeamBmi2DArray {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter the number of persons: "); // Ask for the team size
        int number = scanner.nextInt(); // Store the number of persons

        if (number <= 0) { // Ensure the team size is positive
            System.out.println("Please enter a positive number of persons."); // Report invalid size
            scanner.close(); // Close the keyboard reader before exiting
            return; // Stop the program early
        }

        double[][] personData = new double[number][3]; // Column 0: weight (kg), Column 1: height (m), Column 2: BMI
        String[] weightStatus = new String[number]; // Store the weight status category for each person

        for (int i = 0; i < number; i++) { // Collect positive weight and height for each person
            double weight; // Temporary variable to validate weight input
            do { // Repeat until a positive weight is entered
                System.out.print("Enter positive weight (kg) for person " + (i + 1) + ": "); // Prompt for weight
                weight = scanner.nextDouble(); // Read weight
                if (weight <= 0) { // Reject zero or negative values
                    System.out.println("Weight must be a positive value. Please try again."); // Ask for re-entry
                }
            } while (weight <= 0); // Loop again on invalid weight

            double height; // Temporary variable to validate height input
            do { // Repeat until a positive height is entered
                System.out.print("Enter positive height (meters) for person " + (i + 1) + ": "); // Prompt for height
                height = scanner.nextDouble(); // Read height
                if (height <= 0) { // Reject zero or negative values
                    System.out.println("Height must be a positive value. Please try again."); // Ask for re-entry
                }
            } while (height <= 0); // Loop again on invalid height

            personData[i][0] = weight; // Save weight in column 0
            personData[i][1] = height; // Save height in column 1
        }

        for (int i = 0; i < number; i++) { // Compute BMI and classify weight status for each person
            double weight = personData[i][0]; // Read stored weight
            double height = personData[i][1]; // Read stored height
            double bmi = weight / (height * height); // Calculate BMI using weight / height^2
            personData[i][2] = bmi; // Save calculated BMI in column 2

            if (bmi <= 18.4) { // Check Underweight threshold
                weightStatus[i] = "Underweight"; // Assign Underweight status
            } else if (bmi <= 24.9) { // Check Normal range (18.5 - 24.9)
                weightStatus[i] = "Normal"; // Assign Normal status
            } else if (bmi <= 39.9) { // Check Overweight range (25.0 - 39.9)
                weightStatus[i] = "Overweight"; // Assign Overweight status
            } else { // Handle BMI >= 40.0
                weightStatus[i] = "Obese"; // Assign Obese status
            }
        }

        System.out.println("\n--- Team BMI Report ---"); // Print report header
        for (int i = 0; i < number; i++) { // Display each person's height, weight, BMI, and status
            System.out.printf("Person %d | Height: %.2f m | Weight: %.2f kg | BMI: %.2f | Status: %s%n",
                    (i + 1), personData[i][1], personData[i][0], personData[i][2], weightStatus[i]); // Print formatted row
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}