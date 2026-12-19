package JavaControlFlows.Level1;

/*
3. Write a program to check if the first, second, or third number is the largest of the three.
I/P => number1, number2, number3
O/P => 
Is the first number the largest? ____
Is the second number the largest? ___
Is the third number the largest? ___

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class LargestOfThree {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter first number: "); // Ask for the first number
        int number1 = scanner.nextInt(); // Save the first number

        System.out.print("Enter second number: "); // Ask for the second number
        int number2 = scanner.nextInt(); // Save the second number

        System.out.print("Enter third number: "); // Ask for the third number
        int number3 = scanner.nextInt(); // Save the third number

        boolean isFirstLargest = (number1 >= number2 && number1 >= number3); // Check if the first number is the biggest
        boolean isSecondLargest = (number2 >= number1 && number2 >= number3); // Check if the second number is the biggest
        boolean isThirdLargest = (number3 >= number1 && number3 >= number2); // Check if the third number is the biggest

        System.out.println("Is the first number the largest? " + isFirstLargest); // Show result for first number
        System.out.println("Is the second number the largest? " + isSecondLargest); // Show result for second number
        System.out.println("Is the third number the largest? " + isThirdLargest); // Show result for third number

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
