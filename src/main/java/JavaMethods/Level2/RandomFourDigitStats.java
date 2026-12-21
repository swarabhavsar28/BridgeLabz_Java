package JavaMethods.Level2;

/*
12. Write a program that generates five 4 digit random values and then finds their average
value, and their minimum and maximum value. Use Math.random(), Math.min(), and
Math.max().

Hint =>
a. Write a method that generates array of 4 digit random numbers given the size as a
   parameter as shown in the method signature
   public int[] generate4DigitRandomArray(int size)
b. Write a method to find average, min and max value of an array
   public double[] findAverageMinMax(int[] numbers)

* Author: Swara Bhavsar
* Date: 21-12-2026
*/
import java.util.Arrays; // Bring in Arrays utility for clean printing

// Main container for random 4-digit array statistics
public class RandomFourDigitStats {
    // Generates an array of 4-digit random integers (1000 to 9999)
    public int[] generate4DigitRandomArray(int size) {
        int[] randomNumbers = new int[size]; // Allocate array of requested size
        for (int i = 0; i < size; i++) { // Fill each slot with a 4-digit value
            randomNumbers[i] = (int) (Math.random() * 9000) + 1000; // Scale [0,1) to [1000, 9999]
        }
        return randomNumbers; // Return generated array
    }

    // Computes {average, min, max} for the provided integer array
    public double[] findAverageMinMax(int[] numbers) {
        int min = numbers[0]; // Initialize min with first element
        int max = numbers[0]; // Initialize max with first element
        long sum = 0L; // Accumulate total for average calculation

        for (int num : numbers) { // Scan every element
            sum += num; // Add to sum
            min = Math.min(min, num); // Update minimum using Math.min
            max = Math.max(max, num); // Update maximum using Math.max
        }

        double average = (double) sum / numbers.length; // Compute floating-point average
        return new double[]{average, min, max}; // Return results
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        RandomFourDigitStats stats = new RandomFourDigitStats(); // Instantiate to call instance methods

        int[] values = stats.generate4DigitRandomArray(5); // Generate five 4-digit random numbers
        double[] metrics = stats.findAverageMinMax(values); // Compute average, min, and max

        System.out.println("Generated 4-digit numbers: " + Arrays.toString(values)); // Print array
        System.out.printf("Average: %.2f%n", metrics[0]); // Print average
        System.out.printf("Minimum: %.0f%n", metrics[1]); // Print minimum
        System.out.printf("Maximum: %.0f%n", metrics[2]); // Print maximum
    }
}