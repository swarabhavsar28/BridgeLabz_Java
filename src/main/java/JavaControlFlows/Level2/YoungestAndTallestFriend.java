package JavaControlFlows.Level2;

/*
8. Create a program to find the youngest friends among 3 Amar, Akbar, and Anthony based on their ages and the tallest among the friends based on their heights

Hint =>
a. Take user input for the age and height of the 3 friends and store it in a variable
b. Find the smallest of the 3 ages to find the youngest friend and display it
c. Find the largest of the 3 heights to find the tallest friend and display it

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class YoungestAndTallestFriend {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter Amar's age: "); // Ask for Amar's age
        int amarAge = scanner.nextInt(); // Store Amar's age
        System.out.print("Enter Amar's height (in cm): "); // Ask for Amar's height
        double amarHeight = scanner.nextDouble(); // Store Amar's height

        System.out.print("Enter Akbar's age: "); // Ask for Akbar's age
        int akbarAge = scanner.nextInt(); // Store Akbar's age
        System.out.print("Enter Akbar's height (in cm): "); // Ask for Akbar's height
        double akbarHeight = scanner.nextDouble(); // Store Akbar's height

        System.out.print("Enter Anthony's age: "); // Ask for Anthony's age
        int anthonyAge = scanner.nextInt(); // Store Anthony's age
        System.out.print("Enter Anthony's height (in cm): "); // Ask for Anthony's height
        double anthonyHeight = scanner.nextDouble(); // Store Anthony's height

        String youngestFriend; // Store the name of the youngest friend
        if (amarAge <= akbarAge && amarAge <= anthonyAge) { // Check if Amar has the smallest age
            youngestFriend = "Amar"; // Assign Amar as youngest
        } else if (akbarAge <= amarAge && akbarAge <= anthonyAge) { // Check if Akbar has the smallest age
            youngestFriend = "Akbar"; // Assign Akbar as youngest
        } else { // Otherwise Anthony is the youngest
            youngestFriend = "Anthony"; // Assign Anthony as youngest
        }

        String tallestFriend; // Store the name of the tallest friend
        if (amarHeight >= akbarHeight && amarHeight >= anthonyHeight) { // Check if Amar has the largest height
            tallestFriend = "Amar"; // Assign Amar as tallest
        } else if (akbarHeight >= amarHeight && akbarHeight >= anthonyHeight) { // Check if Akbar has the largest height
            tallestFriend = "Akbar"; // Assign Akbar as tallest
        } else { // Otherwise Anthony is the tallest
            tallestFriend = "Anthony"; // Assign Anthony as tallest
        }

        System.out.println("Youngest friend: " + youngestFriend); // Display the youngest friend
        System.out.println("Tallest friend: " + tallestFriend); // Display the tallest friend

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
