package JavaControlFlows.Level2;

/*
7. Create a program to find the BMI of a person

Hint =>
a. Take user input in double for the weight (in kg) of the person and height (in cm) for the person and store it in the corresponding variable.
b. Use the formula BMI = weight / (height * height). Note unit is kg/m^2. For this convert cm to meter
c. Use the table to determine the weight status of the person
BMI <= 18.4: Underweight
18.5 - 24.9: Normal
25.0 - 39.9: Overweight
>= 40.0: Obese

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class BmiCalculator {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter weight in kg: "); // Ask for weight in kilograms
        double weight = scanner.nextDouble(); // Save weight as a decimal number

        System.out.print("Enter height in cm: "); // Ask for height in centimeters
        double heightCm = scanner.nextDouble(); // Save height in cm as a decimal number

        double heightMeters = heightCm / 100.0; // Convert centimeters to meters (100 cm = 1 m)
        double bmi = weight / (heightMeters * heightMeters); // Calculate Body Mass Index using the formula

        String status; // Store the weight status label
        if (bmi <= 18.4) { // Check if BMI is in the underweight range
            status = "Underweight"; // Set status to Underweight
        } else if (bmi < 25.0) { // Covers 18.5 - 24.9 (including rounding gaps like 18.45)
            status = "Normal"; // Set status to Normal
        } else if (bmi < 40.0) { // Covers 25.0 - 39.9
            status = "Overweight"; // Set status to Overweight
        } else { // Covers 40.0 and above
            status = "Obese"; // Set status to Obese
        }

        System.out.println("BMI: " + bmi); // Print the calculated BMI
        System.out.println("Status: " + status); // Print the weight status

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
