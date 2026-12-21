package JavaMethods.Level3;

/*
5. Extend or Create a NumberChecker utility class with static methods for:
   a. Prime number check
   b. Neon number check (sum of digits of square == number)
   c. Spy number check (sum of digits == product of digits)
   d. Automorphic number check (square ends with the number itself)
   e. Buzz number check (divisible by 7 or ends with 7)

* Author: Swara Bhavsar
* Date: 21-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Utility class containing static number-classification helpers
class NumberCheckerClassification {
    // Check if a number is prime (> 1 with no positive divisors other than 1 and itself)
    public static boolean isPrime(int number) {
        if (number <= 1) { // Reject 0, 1, and negatives
            return false; // Not prime
        }
        if (number == 2) { // 2 is the only even prime
            return true; // Prime
        }
        if (number % 2 == 0) { // Eliminate other even numbers
            return false; // Not prime
        }
        for (int i = 3; (long) i * i <= number; i += 2) { // Test odd divisors up to sqrt(number)
            if (number % i == 0) { // Divisible by i
                return false; // Not prime
            }
        }
        return true; // No divisors found
    }

    // Check if a number is a Neon number (sum of digits of number^2 equals number)
    public static boolean isNeonNumber(int number) {
        if (number < 0) { // Neon numbers are non-negative
            return false; // Return false
        }
        long square = (long) number * number; // Compute square
        int digitSum = 0; // Accumulate sum of digits of square
        while (square > 0) { // Extract digits from square
            digitSum += square % 10; // Add last digit
            square /= 10; // Drop last digit
        }
        return digitSum == number; // Compare sum against original number
    }

    // Check if a number is a Spy number (sum of digits equals product of digits)
    public static boolean isSpyNumber(int number) {
        if (number < 0) { // Spy numbers are evaluated on non-negative integers
            return false; // Return false
        }
        int n = number; // Copy input
        int sum = 0; // Sum of digits
        long product = 1L; // Product of digits
        if (n == 0) { // Handle 0 explicitly
            return true; // sum == 0 and product == 0 if defined as 0; adjust if needed
        }
        while (n > 0) { // Process all digits
            int digit = n % 10; // Extract digit
            sum += digit; // Update sum
            product *= digit; // Update product
            n /= 10; // Drop digit
        }
        return sum == product; // Compare sum and product
    }

    // Check if a number is an Automorphic number (square ends with the number itself)
    public static boolean isAutomorphicNumber(long number) {
        if (number < 0) { // Reject negative inputs
            return false; // Return false
        }
        long square = number * number; // Compute square
        long temp = number; // Track remaining digits to match
        long modulus = 1L; // Compute 10^(digit count)
        while (temp > 0) { // Scale modulus to match number's width
            modulus *= 10L; // Multiply by 10
            temp /= 10L; // Drop digit
        }
        return (square % modulus) == number; // Check trailing digits of square
    }

    // Check if a number is a Buzz number (divisible by 7 or ends with 7)
    public static boolean isBuzzNumber(int number) {
        return (number % 7 == 0) || (Math.abs(number) % 10 == 7); // Check divisibility or trailing 7
    }
}

// Main container demonstrating NumberCheckerClassification static methods
public class NumberCheckerClassificationDemo {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter an integer: "); // Prompt for input number
        int number = scanner.nextInt(); // Read number

        boolean prime = NumberCheckerClassification.isPrime(number); // Check prime
        boolean neon = NumberCheckerClassification.isNeonNumber(number); // Check neon
        boolean spy = NumberCheckerClassification.isSpyNumber(number); // Check spy
        boolean automorphic = NumberCheckerClassification.isAutomorphicNumber(number); // Check automorphic
        boolean buzz = NumberCheckerClassification.isBuzzNumber(number); // Check buzz

        System.out.println("Is Prime number: " + prime); // Display prime result
        System.out.println("Is Neon number: " + neon); // Display neon result
        System.out.println("Is Spy number: " + spy); // Display spy result
        System.out.println("Is Automorphic number: " + automorphic); // Display automorphic result
        System.out.println("Is Buzz number: " + buzz); // Display buzz result

        scanner.close(); // Close Scanner to free memory
    }
}