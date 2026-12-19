package JavaControlFlows.Level1;

/*
7. Write a program SpringSeason that takes two int values month and day from the command line and prints "Its a Spring Season" otherwise prints "Not a Spring Season".

Hint =>
a. Spring Season is from March 20 to June 20

* Author: Swara Bhavsar
* Date: 18-12-2026
*/

// Main container for the program (named SpringSeason to match the question)
public class SpringSeason {
    // Starting point where the program begins running
    public static void main(String[] args) {
        if (args.length < 2) { // Make sure the user passed both month and day when running the program
            System.out.println("Please provide month and day as command-line arguments."); // Show a helpful message if missing
            return; // Stop the program early
        }

        int month = Integer.parseInt(args[0]); // Convert the first command-line text value into a whole number for month
        int day = Integer.parseInt(args[1]); // Convert the second command-line text value into a whole number for day

        boolean isSpring = (month == 3 && day >= 20) // True from March 20 to March 31
                || (month == 4 && day >= 1 && day <= 30) // True for all of April
                || (month == 5 && day >= 1 && day <= 31) // True for all of May
                || (month == 6 && day <= 20); // True from June 1 to June 20

        if (isSpring) { // Check if the date falls inside spring
            System.out.println("Its a Spring Season"); // Print spring message
        } else { // Run if the date is outside spring
            System.out.println("Not a Spring Season"); // Print non-spring message
        }
    }
}
