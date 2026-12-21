package JavaMethods.Level1;

/*
10. Create a program to divide N number of chocolates among M children. Print the number of
chocolates each child will get and also the remaining chocolates
Hint =>
a. Get an integer value from user for the numberOfchocolates and numberOfChildren.
b. Write the method to find the number of chocolates each child gets and number of
remaining chocolates
public static int[] findRemainderAndQuotient(int number, int divisor)

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool to read keyboard input

// Main container for the program
public class ChocolateDistributionMethod {
    // Method returning {remainingChocolates, chocolatesPerChild}
    public static int[] findRemainderAndQuotient(int number, int divisor) {
        int remainder = number % divisor; // Remaining chocolates after even distribution
        int quotient = number / divisor; // Chocolates each child receives
        return new int[]{remainder, quotient}; // Return array with remainder and quotient
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter number of chocolates: "); // Prompt for total chocolates
        int numberOfChocolates = scanner.nextInt(); // Read chocolates

        System.out.print("Enter number of children: "); // Prompt for children count
        int numberOfChildren = scanner.nextInt(); // Read children count

        if (numberOfChildren <= 0) { // Prevent division by zero or negative children
            System.out.println("Number of children must be greater than 0."); // Report error
            scanner.close(); // Close Scanner before exiting
            return; // Stop early
        }

        int[] result = findRemainderAndQuotient(numberOfChocolates, numberOfChildren); // Distribute chocolates
        System.out.println("Chocolates per child: " + result[1]); // Display share per child
        System.out.println("Remaining chocolates: " + result[0]); // Display leftover chocolates

        scanner.close(); // Close Scanner to free memory
    }
}