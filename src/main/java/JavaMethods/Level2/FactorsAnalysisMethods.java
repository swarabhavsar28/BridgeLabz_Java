package JavaMethods.Level2;

/*
1. Create a program to find the factors of a number taken as user input, store the factors in an
array and display the factors. Also find the sum, sum of square of factors and product of the
factors and display the results

Hint =>
a. Take the input for a number
b. Write a static Method to find the factors of the number and save them in an array and
return the array.
c. To find factors and save to array will have two loops. The first loop to find the count and
initialize the array with the count. And the second loop save the factors into the array
d. Write a method to find the sum of the factors using factors array
e. Write a method to find the product of the factors using factors array
f. Write a method to find the sum of square of the factors using Math.pow() method

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class FactorsAnalysisMethods {
    // Static method using two loops: first to count factors, second to populate and return the array
    public static int[] findFactors(int number) {
        int count = 0; // Track how many factors exist
        for (int i = 1; i <= number; i++) { // First loop counts factors
            if (number % i == 0) { // Check divisibility
                count++; // Increment factor count
            }
        }

        int[] factors = new int[count]; // Allocate exact array capacity
        int index = 0; // Track current insertion index
        for (int i = 1; i <= number; i++) { // Second loop stores factors
            if (number % i == 0) { // Check divisibility
                factors[index++] = i; // Save factor and advance index
            }
        }
        return factors; // Return populated factors array
    }

    // Method to compute the sum of all factors
    public static int sumOfFactors(int[] factors) {
        int sum = 0; // Accumulate sum
        for (int factor : factors) { // Iterate through each factor
            sum += factor; // Add factor to sum
        }
        return sum; // Return total sum
    }

    // Method to compute the product of all factors
    public static long productOfFactors(int[] factors) {
        long product = 1L; // Multiplicative identity
        for (int factor : factors) { // Iterate through each factor
            product *= factor; // Multiply into running product
        }
        return product; // Return total product
    }

    // Method to compute the sum of squares of all factors using Math.pow()
    public static double sumOfSquaresOfFactors(int[] factors) {
        double sumOfSquares = 0.0; // Accumulate squared values
        for (int factor : factors) { // Iterate through each factor
            sumOfSquares += Math.pow(factor, 2); // Add factor^2 using Math.pow
        }
        return sumOfSquares; // Return sum of squares
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter a positive integer: "); // Prompt for input number
        int number = scanner.nextInt(); // Read number

        if (number <= 0) { // Validate positive integer input
            System.out.println("Please enter a positive integer greater than 0."); // Report invalid input
            scanner.close(); // Close Scanner before exiting
            return; // Stop early
        }

        int[] factors = findFactors(number); // Obtain factors array

        System.out.print("Factors of " + number + ": "); // Label factors output
        for (int i = 0; i < factors.length; i++) { // Print factors separated by commas
            System.out.print(factors[i] + (i < factors.length - 1 ? ", " : "")); // Print factor
        }
        System.out.println(); // End line

        int sum = sumOfFactors(factors); // Calculate sum
        long product = productOfFactors(factors); // Calculate product
        double sumOfSquares = sumOfSquaresOfFactors(factors); // Calculate sum of squares

        System.out.println("Sum of factors: " + sum); // Display sum
        System.out.println("Product of factors: " + product); // Display product
        System.out.println("Sum of squares of factors: " + sumOfSquares); // Display sum of squares

        scanner.close(); // Close Scanner to free memory
    }
}