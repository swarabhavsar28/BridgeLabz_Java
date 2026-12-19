package JavaControlFlows.Level3;

/*
5. Write a program DayOfWeek that takes a date as input and prints the day of the week that the date falls on. Your program should take three command-line arguments: m (month), d (day), and y (year). For m use 1 for January, 2 for February, and so forth. For output print 0 for Sunday, 1 for Monday, 2 for Tuesday, and so forth. Use the following formulas, for the Gregorian calendar (where / denotes integer division):
y0 = y - (14 - m) / 12
x = y0 + y0/4 - y0/100 + y0/400
m0 = m + 12 * ((14 - m) / 12) - 2
d0 = (d + x + 31m0 / 12) mod 7

* Author: Swara Bhavsar
* Date: 18-12-2026
*/

// Main container for the program (named DayOfWeek to match the prompt)
public class DayOfWeek {
    // Starting point where the program begins running
    public static void main(String[] args) {
        if (args.length < 3) { // Make sure month, day, and year were provided when running the program
            System.out.println("Please provide month, day, and year as command-line arguments (m d y)."); // Show a helpful message
            return; // Stop the program early
        }

        int m = Integer.parseInt(args[0]); // Convert the first argument to month (1 = January, 2 = February, etc.)
        int d = Integer.parseInt(args[1]); // Convert the second argument to day of the month
        int y = Integer.parseInt(args[2]); // Convert the third argument to year

        int y0 = y - (14 - m) / 12; // Adjust the year for the Gregorian calendar formula
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400; // Account for leap years in the adjusted year
        int m0 = m + 12 * ((14 - m) / 12) - 2; // Shift the month index for the formula
        int d0 = (d + x + (31 * m0) / 12) % 7; // Compute day number (0 = Sunday, 1 = Monday, ..., 6 = Saturday)

        System.out.println(d0); // Print the resulting day-of-week number
    }
}
