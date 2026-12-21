package JavaMethods.Level3;

/*
6. Extend or Create a NumberChecker utility class with static methods for:
   1. Find factors of a number using two loops (count loop + populate loop) and return as an array
   2. Greatest factor of a number using the factors array
   3. Sum of factors using the factors array
   4. Product of factors using the factors array
   5. Product of cube of factors using the factors array and Math.pow()
   6. Perfect number check (sum of proper divisors == number)
   7. Abundant number check (sum of proper divisors > number)
   8. Deficient number check (sum of proper divisors < number)
   9. Strong number check (sum of factorial of digits == number)

* Author: Swara Bhavsar
* Date: 21-12-2026
*/
import java.util.Arrays; // Bring in Arrays utility for clean output
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Utility class containing static factor-analysis and number-classification methods
class NumberCheckerFactors {
    // Find all positive factors of a number using two loops: first to count, second to populate
    public static int[] findFactors(int number) {
        if (number <= 0) { // Reject non-positive numbers
            return new int[0]; // Return empty array for invalid input
        }

        int count = 0; // Count total factors
        for (int i = 1; i <= number; i++) { // First loop: count factors
            if (number % i == 0) { // Divisible check
                count++; // Increment factor count
            }
        }

        int[] factors = new int[count]; // Allocate array with exact count
        int index = 0; // Track insertion index
        for (int i = 1; i <= number; i++) { // Second loop: store factors
            if (number % i == 0) { // Divisible check
                factors[index++] = i; // Save factor
            }
        }
        return factors; // Return factors array
    }

    // Find the greatest factor in the factors array
    public static int findGreatestFactor(int[] factors) {
        if (factors == null || factors.length == 0) { // Guard against empty array
            return 0; // No factors available
        }
        int greatest = factors[0]; // Initialize with first factor
        for (int i = 1; i < factors.length; i++) { // Scan remaining factors
            if (factors[i] > greatest) { // Found larger factor
                greatest = factors[i]; // Update greatest
            }
        }
        return greatest; // Return greatest factor
    }

    // Compute the sum of all factors in the factors array
    public static int sumOfFactors(int[] factors) {
        int sum = 0; // Accumulate sum
        for (int factor : factors) { // Iterate over factors
            sum += factor; // Add factor
        }
        return sum; // Return sum
    }

    // Compute the product of all factors in the factors array
    public static long productOfFactors(int[] factors) {
        if (factors == null || factors.length == 0) { // Guard against empty array
            return 0L; // Return 0 if no factors
        }
        long product = 1L; // Multiplicative identity
        for (int factor : factors) { // Iterate over factors
            product *= factor; // Multiply into product
        }
        return product; // Return product
    }

    // Compute the product of cube of all factors using Math.pow()
    public static double productOfCubeOfFactors(int[] factors) {
        if (factors == null || factors.length == 0) { // Guard against empty array
            return 0.0; // Return 0 if no factors
        }
        double productOfCubes = 1.0; // Multiplicative identity
        for (int factor : factors) { // Iterate over factors
            productOfCubes *= Math.pow(factor, 3); // Multiply factor^3
        }
        return productOfCubes; // Return product of cubes
    }

    // Helper to sum proper divisors (all positive divisors excluding the number itself)
    private static int sumOfProperDivisors(int number, int[] factors) {
        int sum = 0; // Accumulate proper divisors
        for (int factor : factors) { // Iterate over factors
            if (factor < number) { // Exclude the number itself
                sum += factor; // Add proper divisor
            }
        }
        return sum; // Return proper divisor sum
    }

    // Check if a number is a perfect number (sum of proper divisors == number)
    public static boolean isPerfectNumber(int number, int[] factors) {
        if (number <= 0) { // Perfect numbers are positive integers
            return false; // Return false
        }
        return sumOfProperDivisors(number, factors) == number; // Compare sum with number
    }

    // Check if a number is an abundant number (sum of proper divisors > number)
    public static boolean isAbundantNumber(int number, int[] factors) {
        if (number <= 0) { // Abundant numbers are positive integers
            return false; // Return false
        }
        return sumOfProperDivisors(number, factors) > number; // Compare sum with number
    }

    // Check if a number is a deficient number (sum of proper divisors < number)
    public static boolean isDeficientNumber(int number, int[] factors) {
        if (number <= 0) { // Deficient numbers are positive integers
            return false; // Return false
        }
        return sumOfProperDivisors(number, factors) < number; // Compare sum with number
    }

    // Helper to compute factorial of a single digit (0..9)
    private static long factorial(int digit) {
        long result = 1L; // Base factorial value
        for (int i = 2; i <= digit; i++) { // Multiply 2..digit
            result *= i; // Update factorial
        }
        return result; // Return factorial
    }

    // Check if a number is a strong number (sum of factorial of digits == number)
    public static boolean isStrongNumber(int number) {
        if (number <= 0) { // Strong numbers are positive integers
            return false; // Return false
        }
        int temp = number; // Copy input for digit extraction
        long sumOfFactorials = 0L; // Accumulate factorials
        while (temp > 0) { // Process each digit
            int digit = temp % 10; // Extract last digit
            sumOfFactorials += factorial(digit); // Add digit!
            temp /= 10; // Drop last digit
        }
        return sumOfFactorials == number; // Compare against original number
    }
}

// Main container demonstrating NumberCheckerFactors static methods
public class NumberCheckerFactorsDemo {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter a positive integer: "); // Prompt for number
        int number = scanner.nextInt(); // Read input number

        if (number <= 0) { // Validate natural/positive input
            System.out.println("Please enter a positive integer greater than 0."); // Report invalid input
            scanner.close(); // Close Scanner before exiting
            return; // Stop early
        }

        int[] factors = NumberCheckerFactors.findFactors(number); // Compute factors array
        int greatestFactor = NumberCheckerFactors.findGreatestFactor(factors); // Greatest factor
        int sum = NumberCheckerFactors.sumOfFactors(factors); // Sum of factors
        long product = NumberCheckerFactors.productOfFactors(factors); // Product of factors
        double productOfCubes = NumberCheckerFactors.productOfCubeOfFactors(factors); // Product of cubed factors

        boolean isPerfect = NumberCheckerFactors.isPerfectNumber(number, factors); // Perfect check
        boolean isAbundant = NumberCheckerFactors.isAbundantNumber(number, factors); // Abundant check
        boolean isDeficient = NumberCheckerFactors.isDeficientNumber(number, factors); // Deficient check
        boolean isStrong = NumberCheckerFactors.isStrongNumber(number); // Strong check

        System.out.println("Factors: " + Arrays.toString(factors)); // Display factors
        System.out.println("Greatest factor: " + greatestFactor); // Display greatest factor
        System.out.println("Sum of factors: " + sum); // Display sum
        System.out.println("Product of factors: " + product); // Display product
        System.out.printf("Product of cube of factors: %.0f%n", productOfCubes); // Display product of cubes
        System.out.println("Is Perfect number: " + isPerfect); // Display perfect status
        System.out.println("Is Abundant number: " + isAbundant); // Display abundant status
        System.out.println("Is Deficient number: " + isDeficient); // Display deficient status
        System.out.println("Is Strong number: " + isStrong); // Display strong status

        scanner.close(); // Close Scanner to free memory
    }
}