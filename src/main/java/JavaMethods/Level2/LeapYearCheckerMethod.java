package JavaMethods.Level2;

/*
3. Write a program that takes a year as input and outputs the Year is a Leap Year or not

Hint =>
a. The LeapYear program only works for year >= 1582, corresponding to a year in the
Gregorian calendar.
b. Also Leap year is divisible by 4 and not divisible by 100 or divisible by 400
c. Write a method to check for Leap Year using the conditions a and b

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class LeapYearCheckerMethod {
    // Method checking Gregorian calendar leap year rules
    public static boolean isLeapYear(int year) {
        if (year < 1582) { // Gregorian calendar rule
            return false; // Out of supported range
        }
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0); // Leap year condition
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a year: "); // Prompt for year
        int year = scanner.nextInt(); // Read year

        if (year < 1582) { // Notify user if outside Gregorian calendar range
            System.out.println("Year must be >= 1582 for the Gregorian calendar. Not a Leap Year."); // Inform user
        } else if (isLeapYear(year)) { // Check leap year status
            System.out.println(year + " is a Leap Year."); // Print leap year result
        } else { // Non-leap year in Gregorian range
            System.out.println(year + " is not a Leap Year."); // Print non-leap year result
        }

        scanner.close(); // Close Scanner to free memory
    }
}
