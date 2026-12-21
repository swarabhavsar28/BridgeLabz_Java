package JavaMethods.Level3;

/*
3. Extend or Create a NumberChecker utility class with static methods for:
   1. Digit count and digit array extraction
   2. Sum of digits using the digits array
   3. Sum of squares of digits using the digits array and Math.pow()
   4. Harshad number check using the digits array (divisible by sum of digits)
   5. Frequency of each digit in a 2D array [digit, frequency]

* Author: Swara Bhavsar
* Date: 21-12-2026
*/
import java.util.Arrays; // Bring in Arrays utility for clean output
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Utility class containing static digit-analysis and Harshad-checking methods
class NumberCheckerExtended {
    // Count the number of digits in a number
    public static int countDigits(long number) {
        long n = Math.abs(number); // Use magnitude
        if (n == 0) { // Zero has 1 digit
            return 1; // Return 1
        }
        int count = 0; // Digit counter
        while (n != 0) { // Loop while digits remain
            n /= 10; // Drop last digit
            count++; // Increment counter
        }
        return count; // Return digit count
    }

    // Store digits of a number in an array (most-significant to least-significant)
    public static int[] toDigitsArray(long number) {
        long n = Math.abs(number); // Use magnitude
        int count = countDigits(n); // Determine array size
        int[] digits = new int[count]; // Allocate digits array
        for (int i = count - 1; i >= 0; i--) { // Fill from end to start
            digits[i] = (int) (n % 10); // Extract last digit
            n /= 10; // Remove last digit
        }
        return digits; // Return digits array
    }

    // Find the sum of digits using the digits array
    public static int sumOfDigits(int[] digits) {
        int sum = 0; // Accumulate sum
        for (int digit : digits) { // Iterate through each digit
            sum += digit; // Add digit to sum
        }
        return sum; // Return digit sum
    }

    // Find the sum of squares of digits using the digits array and Math.pow()
    public static double sumOfSquaresOfDigits(int[] digits) {
        double sumOfSquares = 0.0; // Accumulate squared digits
        for (int digit : digits) { // Iterate through each digit
            sumOfSquares += Math.pow(digit, 2); // Add digit^2
        }
        return sumOfSquares; // Return sum of squares
    }

    // Check whether a number is a Harshad (Niven) number using its digits array
    public static boolean isHarshadNumber(long number, int[] digits) {
        int digitSum = sumOfDigits(digits); // Compute sum of digits
        if (digitSum == 0) { // Avoid division by zero
            return false; // Zero cannot be a Harshad number
        }
        return Math.abs(number) % digitSum == 0; // Divisible by sum of digits
    }

    // Build a 2D frequency array: column 0 = digit (0..9), column 1 = frequency
    public static int[][] digitFrequency2D(int[] digits) {
        int[] counts = new int[10]; // Track frequency of digits 0-9
        for (int digit : digits) { // Tally each digit
            counts[digit]++; // Increment count for digit
        }

        int[][] frequencyTable = new int[10][2]; // 10 rows, 2 columns
        for (int d = 0; d < 10; d++) { // Populate 2D table
            frequencyTable[d][0] = d; // First column: digit
            frequencyTable[d][1] = counts[d]; // Second column: frequency
        }
        return frequencyTable; // Return 2D frequency array
    }
}

// Main container demonstrating NumberCheckerExtended static methods
public class NumberCheckerHarshadDemo {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter an integer: "); // Prompt for input number
        long number = scanner.nextLong(); // Read number

        int count = NumberCheckerExtended.countDigits(number); // Count digits
        int[] digits = NumberCheckerExtended.toDigitsArray(number); // Extract digits array
        int digitSum = NumberCheckerExtended.sumOfDigits(digits); // Compute sum of digits
        double sumOfSquares = NumberCheckerExtended.sumOfSquaresOfDigits(digits); // Compute sum of squares
        boolean harshad = NumberCheckerExtended.isHarshadNumber(number, digits); // Check Harshad status
        int[][] frequencyTable = NumberCheckerExtended.digitFrequency2D(digits); // Build 2D frequency array

        System.out.println("Digit count: " + count); // Display count
        System.out.println("Digits array: " + Arrays.toString(digits)); // Display digits
        System.out.println("Sum of digits: " + digitSum); // Display sum
        System.out.printf("Sum of squares of digits: %.0f%n", sumOfSquares); // Display sum of squares
        System.out.println("Is Harshad number: " + harshad); // Display Harshad result

        System.out.println("\nDigit Frequency Table (Digit | Frequency):"); // Table header
        for (int[] row : frequencyTable) { // Print each row of the 2D array
            System.out.println("  " + row[0] + "   |     " + row[1]); // Display digit and frequency
        }

        scanner.close(); // Close Scanner to free memory
    }
}
