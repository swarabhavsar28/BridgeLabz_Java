package JavaMethods.Level3;
/*
8. Create a program to display a calendar for a given month and year. The program should take
the month and year as input from the user and display the calendar for that month. E.g. for
07 2005 user input, the program should display the calendar as shown in the example.

Hint =>
a. Write a Method to get the name of the month using a month names array.
b. Write a Method to get the number of days in the month using a days array, adjusting February
   for Leap Year (>= 1582 Gregorian rule).
c. Write a Method to get the first day of the month using the Gregorian calendar algorithm.
d. Display the calendar using two loops: one for leading indentation up to the start weekday,
   and one to print days 1..N with %3d, wrapping after Saturday.

Explanation =>
Validates month and year input, resolves the month name and day count (including leap-year
February), computes the weekday index of the 1st via the Gregorian formula, prints leading
blank columns for indentation, and renders days in aligned 7-column rows.

* Author: Swara Bhavsar
* Date: 21-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for Gregorian calendar rendering (distinct name to avoid file conflicts)
public class CalendarDisplay {
    private static final String[] MONTH_NAMES = { // Names of the 12 months
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
    };

    private static final int[] DAYS_IN_MONTH = { // Standard day counts for months 1..12
            31, 28, 31, 30, 31, 30,
            31, 31, 30, 31, 30, 31
    };

    // Return the name of the month for values 1..12
    public static String getMonthName(int month) {
        return MONTH_NAMES[month - 1]; // Map 1-based month to 0-based index
    }

    // Check Gregorian leap year rule (valid for years >= 1582)
    public static boolean isLeapYear(int year) {
        if (year < 1582) { // Outside Gregorian calendar range
            return false; // Not a Gregorian leap year
        }
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0); // Leap-year condition
    }

    // Return the number of days in the given month and year
    public static int getDaysInMonth(int month, int year) {
        if (month == 2 && isLeapYear(year)) { // February in a leap year
            return 29; // Leap year February
        }
        return DAYS_IN_MONTH[month - 1]; // Standard month length
    }

    // Calculate day of week using Gregorian algorithm (0 = Sun, 1 = Mon, ..., 6 = Sat)
    public static int getFirstDayOfMonth(int day, int month, int year) {
        int y0 = year - (14 - month) / 12; // Adjusted year
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400; // Leap-year offset
        int m0 = month + 12 * ((14 - month) / 12) - 2; // Adjusted month
        return (day + x + (31 * m0) / 12) % 7; // Weekday index in [0..6]
    }

    // Render the formatted monthly calendar
    public static void displayCalendar(int month, int year) {
        String monthName = getMonthName(month); // Resolve month title
        int totalDays = getDaysInMonth(month, year); // Resolve month length
        int firstDay = getFirstDayOfMonth(1, month, year); // Weekday of the 1st

        System.out.println("\n" + monthName + " " + year); // Print header
        System.out.println("Sun Mon Tue Wed Thu Fri Sat"); // Print day columns

        // First loop: indent blank columns before the 1st of the month
        for (int i = 0; i < firstDay; i++) { // Repeat for each skipped weekday
            System.out.print("    "); // Print 4-char blank slot aligned with %3d + space
        }

        // Second loop: print each day right-aligned with %3d and wrap after Saturday
        for (int day = 1; day <= totalDays; day++) { // Iterate 1..totalDays
            System.out.printf("%3d ", day); // Format day in width 3
            if ((day + firstDay) % 7 == 0) { // End of Saturday column
                System.out.println(); // Move to next week row
            }
        }

        if ((totalDays + firstDay) % 7 != 0) { // Ensure trailing newline if incomplete row
            System.out.println(); // Finish calendar block
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter month (1-12): "); // Prompt for month
        int month = scanner.nextInt(); // Read month

        System.out.print("Enter year (e.g., 2005): "); // Prompt for year
        int year = scanner.nextInt(); // Read year

        if (month < 1 || month > 12) { // Validate month range
            System.out.println("Invalid month. Please enter a value between 1 and 12."); // Report error
            scanner.close(); // Close Scanner before exiting
            return; // Stop early
        }

        if (year < 1582) { // Warn if outside Gregorian calendar range
            System.out.println("Note: Gregorian calendar rules officially start in 1582."); // Inform user
        }

        displayCalendar(month, year); // Render requested calendar
        scanner.close(); // Close Scanner to free memory
    }
}