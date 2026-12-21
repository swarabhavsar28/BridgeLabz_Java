package JavaArrays.Level1;

/*
9. Create a 2D array (matrix) from user input and copy its elements into a 1D array.

* Author: Swara Bhavsar
* Date: 20-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class MatrixTo1DArray {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter number of rows: "); // Ask for the matrix row count
        int rows = scanner.nextInt(); // Store the row count

        System.out.print("Enter number of columns: "); // Ask for the matrix column count
        int columns = scanner.nextInt(); // Store the column count

        int[][] matrix = new int[rows][columns]; // Create the 2D array to hold matrix values

        for (int r = 0; r < rows; r++) { // Loop through each row
            for (int c = 0; c < columns; c++) { // Loop through each column in the current row
                System.out.print("Enter element at [" + r + "][" + c + "]: "); // Prompt for the cell value
                matrix[r][c] = scanner.nextInt(); // Save the value into the 2D array
            }
        }

        int[] array = new int[rows * columns]; // Create a 1D array big enough for every element
        int index = 0; // Track the next open slot in the 1D array

        for (int r = 0; r < rows; r++) { // Outer loop visits each row of the matrix
            for (int c = 0; c < columns; c++) { // Inner loop visits each column of the matrix
                array[index] = matrix[r][c]; // Copy the matrix element into the 1D array
                index++; // Move to the next position in the 1D array
            }
        }

        System.out.print("1D array elements: "); // Print a label for the output
        for (int i = 0; i < array.length; i++) { // Iterate through all copied elements
            System.out.print(array[i] + (i < array.length - 1 ? ", " : "")); // Print each value separated by commas
        }
        System.out.println(); // End the line

        scanner.close(); // Close the keyboard reader to free up memory
    }
}