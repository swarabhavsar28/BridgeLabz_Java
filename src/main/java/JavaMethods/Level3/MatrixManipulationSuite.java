package JavaMethods.Level3;

/*
13. Write a program to perform matrix manipulation operations like addition, subtraction,
multiplication, and transpose. Also find the determinant and inverse of a matrix. The
program should take random matrices as input and display the result of the operations.

Hint =>
a. Write a Method to create a random matrix taking rows and columns as parameters.
b. Write a Method to add two matrices.
c. Write a Method to subtract two matrices.
d. Write a Method to multiply two matrices.
e. Write a Method to find the transpose of a matrix.
f. Write a Method to find the determinant of a 2x2 matrix.
g. Write a Method to find the determinant of a 3x3 matrix.
h. Write a Method to find the inverse of a 2x2 matrix.
i. Write a Method to find the inverse of a 3x3 matrix.
j. Write a Method to display a matrix.

Explanation =>
Generates random matrices for validation, checks dimension compatibility for addition,
subtraction, and multiplication, computes transpose, evaluates 2x2 and 3x3 determinants,
computes matrix inverses via adjugate/determinant (guarding singular matrices), and
prints all outputs cleanly.

* Author: Swara Bhavsar
* Date: 21-12-2026
*/
import java.util.Scanner; // Bring in Scanner to read keyboard input

// Main container for matrix creation, algebra operations, determinants, inverses, and display
public class MatrixManipulationSuite {
    private static final double EPSILON = 1e-9; // Near-zero threshold for singularity checks

    // a. Create a random matrix of size rows x cols with values in [minVal, maxVal]
    public static double[][] createRandomMatrix(int rows, int cols, int minVal, int maxVal) {
        double[][] matrix = new double[rows][cols]; // Allocate matrix
        int span = maxVal - minVal + 1; // Inclusive range width
        for (int i = 0; i < rows; i++) { // Iterate rows
            for (int j = 0; j < cols; j++) { // Iterate columns
                matrix[i][j] = (int) (Math.random() * span) + minVal; // Populate random integer stored as double
            }
        }
        return matrix; // Return generated matrix
    }

    // b. Add two matrices of identical dimensions
    public static double[][] addMatrices(double[][] a, double[][] b) {
        int rows = a.length; // Row count
        int cols = a[0].length; // Column count
        double[][] result = new double[rows][cols]; // Sum matrix
        for (int i = 0; i < rows; i++) { // Iterate rows
            for (int j = 0; j < cols; j++) { // Iterate columns
                result[i][j] = a[i][j] + b[i][j]; // Element-wise addition
            }
        }
        return result; // Return sum
    }

    // c. Subtract matrix B from matrix A (identical dimensions required)
    public static double[][] subtractMatrices(double[][] a, double[][] b) {
        int rows = a.length; // Row count
        int cols = a[0].length; // Column count
        double[][] result = new double[rows][cols]; // Difference matrix
        for (int i = 0; i < rows; i++) { // Iterate rows
            for (int j = 0; j < cols; j++) { // Iterate columns
                result[i][j] = a[i][j] - b[i][j]; // Element-wise subtraction
            }
        }
        return result; // Return difference
    }

    // d. Multiply matrix A (m x n) by matrix B (n x p) -> (m x p)
    public static double[][] multiplyMatrices(double[][] a, double[][] b) {
        int rowsA = a.length; // m
        int colsA = a[0].length; // n
        int colsB = b[0].length; // p
        double[][] product = new double[rowsA][colsB]; // Product matrix

        for (int i = 0; i < rowsA; i++) { // Row of A
            for (int j = 0; j < colsB; j++) { // Column of B
                double sum = 0.0; // Dot-product accumulator
                for (int k = 0; k < colsA; k++) { // Shared dimension
                    sum += a[i][k] * b[k][j]; // Accumulate product
                }
                product[i][j] = sum; // Store entry
            }
        }
        return product; // Return product
    }

    // e. Compute transpose M^T of a matrix
    public static double[][] transposeMatrix(double[][] matrix) {
        int rows = matrix.length; // Original rows
        int cols = matrix[0].length; // Original columns
        double[][] transposed = new double[cols][rows]; // Swapped dimensions
        for (int i = 0; i < rows; i++) { // Iterate rows
            for (int j = 0; j < cols; j++) { // Iterate columns
                transposed[j][i] = matrix[i][j]; // Flip indices
            }
        }
        return transposed; // Return transpose
    }

    // f. Determinant of a 2x2 matrix: ad - bc
    public static double determinant2x2(double[][] m) {
        return (m[0][0] * m[1][1]) - (m[0][1] * m[1][0]); // Laplace formula for 2x2
    }

    // g. Determinant of a 3x3 matrix using cofactor expansion along row 0
    public static double determinant3x3(double[][] m) {
        double c00 = (m[1][1] * m[2][2]) - (m[1][2] * m[2][1]); // Minor (0,0)
        double c01 = (m[1][0] * m[2][2]) - (m[1][2] * m[2][0]); // Minor (0,1)
        double c02 = (m[1][0] * m[2][1]) - (m[1][1] * m[2][0]); // Minor (0,2)
        return (m[0][0] * c00) - (m[0][1] * c01) + (m[0][2] * c02); // Determinant value
    }

    // h. Inverse of a 2x2 matrix; returns null if singular (det == 0)
    public static double[][] inverse2x2(double[][] m) {
        double det = determinant2x2(m); // Compute determinant
        if (Math.abs(det) <= EPSILON) { // Singular matrix check
            return null; // No inverse exists
        }
        double invDet = 1.0 / det; // Scaling factor
        return new double[][] { // Adjugate divided by determinant
                { m[1][1] * invDet, -m[0][1] * invDet },
                { -m[1][0] * invDet, m[0][0] * invDet }
        };
    }

    // i. Inverse of a 3x3 matrix via cofactor/adjugate; returns null if singular (det == 0)
    public static double[][] inverse3x3(double[][] m) {
        double det = determinant3x3(m); // Compute determinant
        if (Math.abs(det) <= EPSILON) { // Singular matrix check
            return null; // No inverse exists
        }

        double[][] cofactor = new double[3][3]; // Matrix of cofactors
        for (int r = 0; r < 3; r++) { // Row index
            for (int c = 0; c < 3; c++) { // Column index
                double[][] minor = new double[2][2]; // 2x2 submatrix
                int mr = 0; // Minor row pointer
                for (int i = 0; i < 3; i++) { // Source row
                    if (i == r) continue; // Skip current row
                    int mc = 0; // Minor col pointer
                    for (int j = 0; j < 3; j++) { // Source col
                        if (j == c) continue; // Skip current col
                        minor[mr][mc++] = m[i][j]; // Copy minor entry
                    }
                    mr++; // Advance minor row
                }
                double sign = ((r + c) % 2 == 0) ? 1.0 : -1.0; // Checkerboard sign
                cofactor[r][c] = sign * determinant2x2(minor); // Store cofactor
            }
        }

        double[][] adjugate = transposeMatrix(cofactor); // Adjugate = cofactor^T
        double[][] inverse = new double[3][3]; // Final inverse matrix
        double invDet = 1.0 / det; // Scaling factor
        for (int i = 0; i < 3; i++) { // Scale every entry
            for (int j = 0; j < 3; j++) { // Column loop
                inverse[i][j] = adjugate[i][j] * invDet; // Apply 1/det
            }
        }
        return inverse; // Return 3x3 inverse
    }

    // j. Display a matrix with aligned numeric formatting
    public static void displayMatrix(String label, double[][] matrix) {
        System.out.println("\n" + label + ":"); // Print matrix title
        if (matrix == null) { // Handle non-existent inverse
            System.out.println("  [Not invertible / singular matrix]"); // Inform user
            return; // Exit display
        }
        for (double[] row : matrix) { // Iterate rows
            System.out.print("  [ "); // Left bracket
            for (double val : row) { // Iterate columns
                System.out.printf("%8.2f ", val); // Aligned cell
            }
            System.out.println("]"); // Right bracket
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create reader connected to keyboard

        System.out.print("Enter rows for Matrix A: "); // Prompt rows A
        int rowsA = scanner.nextInt(); // Read rows A
        System.out.print("Enter cols for Matrix A: "); // Prompt cols A
        int colsA = scanner.nextInt(); // Read cols A

        System.out.print("Enter rows for Matrix B: "); // Prompt rows B
        int rowsB = scanner.nextInt(); // Read rows B
        System.out.print("Enter cols for Matrix B: "); // Prompt cols B
        int colsB = scanner.nextInt(); // Read cols B

        if (rowsA <= 0 || colsA <= 0 || rowsB <= 0 || colsB <= 0) { // Validate positive dimensions
            System.out.println("Matrix dimensions must be positive integers."); // Report error
            scanner.close(); // Close Scanner before exiting
            return; // Stop early
        }

        double[][] matrixA = createRandomMatrix(rowsA, colsA, -9, 9); // Generate random A
        double[][] matrixB = createRandomMatrix(rowsB, colsB, -9, 9); // Generate random B

        displayMatrix("Matrix A (Random)", matrixA); // Display A
        displayMatrix("Matrix B (Random)", matrixB); // Display B

        if (rowsA == rowsB && colsA == colsB) { // Addition/subtraction require identical shapes
            displayMatrix("A + B", addMatrices(matrixA, matrixB)); // Display sum
            displayMatrix("A - B", subtractMatrices(matrixA, matrixB)); // Display difference
        } else { // Incompatible shapes
            System.out.println("\nAddition/Subtraction skipped: A and B must have the same dimensions."); // Notice
        }

        if (colsA == rowsB) { // Multiplication requires colsA == rowsB
            displayMatrix("A * B", multiplyMatrices(matrixA, matrixB)); // Display product
        } else { // Incompatible shapes
            System.out.println("\nMultiplication skipped: columns of A must equal rows of B."); // Notice
        }

        displayMatrix("Transpose of A (A^T)", transposeMatrix(matrixA)); // Display A^T
        displayMatrix("Transpose of B (B^T)", transposeMatrix(matrixB)); // Display B^T

        if (rowsA == 2 && colsA == 2) { // 2x2 determinant and inverse for A
            double detA = determinant2x2(matrixA); // Compute det(A)
            System.out.printf("%nDeterminant of A (2x2): %.2f%n", detA); // Display det(A)
            displayMatrix("Inverse of A (2x2)", inverse2x2(matrixA)); // Display A^-1
        } else if (rowsA == 3 && colsA == 3) { // 3x3 determinant and inverse for A
            double detA = determinant3x3(matrixA); // Compute det(A)
            System.out.printf("%nDeterminant of A (3x3): %.2f%n", detA); // Display det(A)
            displayMatrix("Inverse of A (3x3)", inverse3x3(matrixA)); // Display A^-1
        }

        if (rowsB == 2 && colsB == 2) { // 2x2 determinant and inverse for B
            double detB = determinant2x2(matrixB); // Compute det(B)
            System.out.printf("%nDeterminant of B (2x2): %.2f%n", detB); // Display det(B)
            displayMatrix("Inverse of B (2x2)", inverse2x2(matrixB)); // Display B^-1
        } else if (rowsB == 3 && colsB == 3) { // 3x3 determinant and inverse for B
            double detB = determinant3x3(matrixB); // Compute det(B)
            System.out.printf("%nDeterminant of B (3x3): %.2f%n", detB); // Display det(B)
            displayMatrix("Inverse of B (3x3)", inverse3x3(matrixB)); // Display B^-1
        }

        scanner.close(); // Close Scanner to free memory
    }
}
