package JavaControlFlows.Level2;

/*
1. Write a LeapYear program that takes a year as input and outputs the Year is a Leap Year or not a Leap Year. 
Hint => 
-The LeapYear program only works for year >= 1582, corresponding to a year in the Gregorian calendar. So ensure to check for the same. 
-Further, the Leap Year is a Year divisible by 4 and not 100 unless it is divisible by 400. E.g. 1800 is not a Leap Year and 2000 is a Leap Year.
-Write code having multiple if else statements based on conditions provided above and a second part having only one if statement and multiple logical conditions.

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class LeapYear {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a year: "); // Ask the user to type a year
        int year = scanner.nextInt(); // Save the year entered by the user

        // Part 1: Using multiple if-else statements
        if (year < 1582) { // Check if the year is before the Gregorian calendar started
            System.out.println("Part 1 (if-else): The year must be 1582 or later."); // Explain the calendar limit
        } else if (year % 400 == 0) { // Years divisible by 400 are always leap years
            System.out.println("Part 1 (if-else): " + year + " is a Leap Year."); // Print leap year result
        } else if (year % 100 == 0) { // Years divisible by 100 (but not 400) are not leap years
            System.out.println("Part 1 (if-else): " + year + " is not a Leap Year."); // Print non-leap year result
        } else if (year % 4 == 0) { // Remaining years divisible by 4 are leap years
            System.out.println("Part 1 (if-else): " + year + " is a Leap Year."); // Print leap year result
        } else { // All other years are not leap years
            System.out.println("Part 1 (if-else): " + year + " is not a Leap Year."); // Print non-leap year result
        }

        // Part 2: Using a single if statement with multiple logical conditions
        if (year >= 1582 && ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))) { // Check Gregorian rule and leap-year math in one condition
            System.out.println("Part 2 (single if): " + year + " is a Leap Year."); // Print leap year result
        } else { // Handle years before 1582 or non-leap years
            System.out.println("Part 2 (single if): " + year + " is not a Leap Year."); // Print non-leap year result
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
