package JavaMethods.Level3;

/*
2. NumberChecker utility class with static methods for digit count, digit array extraction,
   duck number check, Armstrong number check, largest/second-largest, and smallest/second-smallest.

* Author: Swara Bhavsar
* Date: 21-12-2026
*/
import java.util.Arrays; // Bring in Arrays utility for clean output
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Utility class with static digit-analysis helpers
class NumberChecker {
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

    // Check whether the digits array contains a non-zero digit
    public static boolean isDuckNumber(int[] digits) {
        for (int d : digits) { // Inspect each digit
            if (d != 0) { // Non-zero digit found
                return true; // Valid duck number per prompt rule
            }
        }
        return false; // All digits are zero
    }

    // Check whether the number equals the sum of its digits raised to the digit count
    public static boolean isArmstrongNumber(long number, int[] digits) {
        if (number < 0) { // Negative numbers are not Armstrong numbers
            return false; // Return false
        }
        int power = digits.length; // Exponent equals number of digits
        long sum = 0; // Accumulate powered digits
        for (int d : digits) { // Sum d^power
            sum += (long) Math.pow(d, power); // Add powered digit
        }
        return sum == number; // Compare sum against original number
    }

    // Find largest and second-largest elements in digits array using Integer.MIN_VALUE
    public static int[] findLargestAndSecondLargest(int[] digits) {
        int largest = Integer.MIN_VALUE; // Initialize largest
        int secondLargest = Integer.MIN_VALUE; // Initialize second largest

        for (int d : digits) { // Scan every digit
            if (d > largest) { // New largest found
                secondLargest = largest; // Demote previous largest
                largest = d; // Update largest
            } else if (d > secondLargest && d != largest) { // Distinct second largest
                secondLargest = d; // Update second largest
            }
        }
        return new int[]{largest, secondLargest}; // Return both values
    }

    // Find smallest and second-smallest elements in digits array using Integer.MAX_VALUE
    public static int[] findSmallestAndSecondSmallest(int[] digits) {
        int smallest = Integer.MAX_VALUE; // Initialize smallest
        int secondSmallest = Integer.MAX_VALUE; // Initialize second smallest

        for (int d : digits) { // Scan every digit
            if (d < smallest) { // New smallest found
                secondSmallest = smallest; // Demote previous smallest
                smallest = d; // Update smallest
            } else if (d < secondSmallest && d != smallest) { // Distinct second smallest
                secondSmallest = d; // Update second smallest
            }
        }
        return new int[]{smallest, secondSmallest}; // Return both values
    }
}

// Main container demonstrating NumberChecker static methods
public class NumberCheckerDemo {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter an integer: "); // Prompt for number
        long number = scanner.nextLong(); // Read number

        int count = NumberChecker.countDigits(number); // Count digits
        int[] digits = NumberChecker.toDigitsArray(number); // Extract digits array
        boolean duck = NumberChecker.isDuckNumber(digits); // Check duck condition
        boolean armstrong = NumberChecker.isArmstrongNumber(number, digits); // Check Armstrong condition
        int[] largestTwo = NumberChecker.findLargestAndSecondLargest(digits); // Largest & second largest
        int[] smallestTwo = NumberChecker.findSmallestAndSecondSmallest(digits); // Smallest & second smallest

        System.out.println("Digit count: " + count); // Display digit count
        System.out.println("Digits array: " + Arrays.toString(digits)); // Display digits array
        System.out.println("Is Duck number: " + duck); // Display duck result
        System.out.println("Is Armstrong number: " + armstrong); // Display Armstrong result
        System.out.println("Largest: " + largestTwo[0]
                + ", Second Largest: " + (largestTwo[1] == Integer.MIN_VALUE ? "N/A" : largestTwo[1])); // Display top two
        System.out.println("Smallest: " + smallestTwo[0]
                + ", Second Smallest: " + (smallestTwo[1] == Integer.MAX_VALUE ? "N/A" : smallestTwo[1])); // Display bottom two

        scanner.close(); // Close Scanner to free memory
    }
}
