package JavaMethods.Level1;

/*
6. Write a program SpringSeason that takes two int values month and day from the command
line and prints “Its a Spring Season” otherwise prints “Not a Spring Season”.

Hint => Spring Season is from March 20 to June 20. Write a Method to check for Spring
season and return a boolean true or false

* Author: Swara Bhavsar
* Date: 20-12-2026
*/

// Main container for the program
public class SpringSeasonMethod {
    // Method to check whether the given month and day fall within March 20 to June 20
    public static boolean isSpringSeason(int month, int day) {
        if (month == 3 && day >= 20 && day <= 31) { // March 20 through March 31
            return true; // In spring season
        } else if (month == 4 && day >= 1 && day <= 30) { // All of April
            return true; // In spring season
        } else if (month == 5 && day >= 1 && day <= 31) { // All of May
            return true; // In spring season
        } else if (month == 6 && day >= 1 && day <= 20) { // June 1 through June 20
            return true; // In spring season
        } else { // Any date outside the range
            return false; // Not in spring season
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        if (args.length < 2) { // Ensure two command-line arguments were supplied
            System.out.println("Please provide month and day as command-line arguments."); // Inform the user
            return; // Exit early
        }

        int month = Integer.parseInt(args[0]); // Parse month from first argument
        int day = Integer.parseInt(args[1]); // Parse day from second argument

        if (isSpringSeason(month, day)) { // Evaluate spring season check
            System.out.println("Its a Spring Season"); // Print matching prompt message
        } else { // Outside spring season
            System.out.println("Not a Spring Season"); // Print non-matching prompt message
        }
    }
}