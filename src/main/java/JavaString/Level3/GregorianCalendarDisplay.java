package JavaString.Level3;

/*
9. Create a program to display a calendar for a given month and year using the Gregorian
calendar algorithm.

Hint =>
1. Write a method to get the name of the month from a month names array.
2. Write a method to get the number of days in the month (checking leap year for February).
3. Write a method to compute the first day of the month using:
   y0 = y - (14 - m) / 12
   x  = y0 + y0 / 4 - y0 / 100 + y0 / 400
   m0 = m + 12 * ((14 - m) / 12) - 2
   d0 = (d + x + 31 * m0 / 12) % 7
4. Display the calendar using 2 for loops: leading spaces for the first day, then days
   right-justified with %3d, moving to a new line after Saturday.

Explanation =>
Reads month (1-12) and year, resolves month name, leap-year-adjusted day count, and starting
weekday via the Gregorian formula, and renders a neatly aligned monthly calendar grid.

* Author: Swara Bhavsar
* Date: 22-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for displaying a Gregorian monthly calendar
public class GregorianCalendarDisplay {
    private static final String[] MONTH_NAMES = { // 1-indexed month labels
            "", "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
    };

    private static final int[] DAYS_IN_MONTH = { // Standard days per month (1-indexed)
            0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31
    };

    // Return the name of the month (1..12)
    public static String getMonthName(int month) {
        return MONTH_NAMES[month]; // Lookup month name
    }

    // Check whether a given year is a leap year
    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0); // Gregorian leap rule
    }

    // Return the number of days in the given month and year
    public static int getDaysInMonth(int month, int year) {
        if (month == 2 && isLeapYear(year)) { // February in a leap year
            return 29; // Leap day
        }
        return DAYS_IN_MONTH[month]; // Standard day count
    }

    // Compute starting day of the week (0=Sun .. 6=Sat) using Gregorian calendar algorithm
    public static int getFirstDayOfMonth(int month, int year) {
        int d = 1; // First day of month
        int y0 = year - (14 - month) / 12; // Adjusted year
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400; // Leap year offset
        int m0 = month + 12 * ((14 - month) / 12) - 2; // Adjusted month
        return (d + x + (31 * m0) / 12) % 7; // Day of week index (0=Sun..6=Sat)
    }

    // Display the formatted calendar grid
    public static void displayCalendar(int month, int year) {
        String monthName = getMonthName(month); // Month title
        int numDays = getDaysInMonth(month, year); // Days in month
        int startDay = getFirstDayOfMonth(month, year); // Starting weekday (0..6)

        System.out.println("\n" + monthName + " " + year); // Calendar heading
        System.out.println("Sun Mon Tue Wed Thu Fri Sat"); // Weekday header

        for (int i = 0; i < startDay; i++) { // First loop: indent up to startDay
            System.out.print("    "); // 4 spaces to match "%3d " column width
        }

        for (int day = 1; day <= numDays; day++) { // Second loop: print each day
            System.out.printf("%3d ", day); // Right-justified in width 3
            if ((day + startDay) % 7 == 0) { // End of Saturday column
                System.out.println(); // Move to next line
            }
        }
        if ((numDays + startDay) % 7 != 0) { // Trailing newline if month didn't end on Saturday
            System.out.println(); // Clean ending line
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter month (1-12): "); // Prompt month
        int month = scanner.nextInt(); // Read month

        System.out.print("Enter year: "); // Prompt year
        int year = scanner.nextInt(); // Read year

        if (month < 1 || month > 12 || year < 1) { // Validate month/year
            System.out.println("Invalid month or year."); // Report error
            scanner.close(); // Close Scanner before exiting
            return; // Stop early
        }

        displayCalendar(month, year); // Render calendar
        scanner.close(); // Close Scanner to free memory
    }
}