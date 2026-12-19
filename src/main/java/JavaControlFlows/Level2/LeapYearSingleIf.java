package JavaControlFlows.Level2;

/*
2. Rewrite program 1 to determine Leap Year with single if condition using logical and && and or || operators

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class LeapYearSingleIf {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a year: "); // Ask the user to type a year
        int year = scanner.nextInt(); // Save the year entered by the user

        if (year >= 1582 && ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))) { // Check Gregorian rule, leap-year math, and 400-year exceptions together
            System.out.println(year + " is a Leap Year."); // Print that it is a leap year
        } else { // Run if the year is before 1582 or does not match leap-year rules
            System.out.println(year + " is not a Leap Year."); // Print that it is not a leap year
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
