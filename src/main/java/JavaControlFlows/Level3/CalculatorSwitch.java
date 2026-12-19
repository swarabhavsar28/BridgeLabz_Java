package JavaControlFlows.Level3;

/*
6. Write a program to create a calculator using switch...case.

Hint =>
a. Create two double variables named first and second and a String variable named op.
b. Get input values for all variables.
c. The input for the operator can only be one of the four values: "+", "-", "*" or "/".
d. Run a for loop from i = 1 to i < number.
e. Based on the input value of the op, perform specific operations using the switch...case statement and print the result.
f. If op is +, perform addition between first and second; if it is -, perform subtraction and so on.
g. If op is neither of those 4 values, print Invalid Operator.

* Author: Swara Bhavsar
* Date: 18-12-2026
*/
import java.util.Scanner; // Bring in the Scanner tool so the program can read keyboard input

// Main container for the program
public class CalculatorSwitch {
    // Starting point where the program begins running
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Create a reader connected to the keyboard

        System.out.print("Enter first number: "); // Ask for the first number
        double first = scanner.nextDouble(); // Store the first number

        System.out.print("Enter second number: "); // Ask for the second number
        double second = scanner.nextDouble(); // Store the second number

        System.out.print("Enter operator (+, -, *, /): "); // Ask for the math operator
        String op = scanner.next(); // Store the operator text

        switch (op) { // Choose the calculation based on the operator entered
            case "+": // Handle addition
                System.out.println("Result: " + (first + second)); // Add the two numbers and print
                break; // Exit the switch block
            case "-": // Handle subtraction
                System.out.println("Result: " + (first - second)); // Subtract the second number from the first and print
                break; // Exit the switch block
            case "*": // Handle multiplication
                System.out.println("Result: " + (first * second)); // Multiply the two numbers and print
                break; // Exit the switch block
            case "/": // Handle division
                if (second == 0) { // Guard against dividing by zero
                    System.out.println("Cannot divide by zero."); // Warn the user
                } else { // Safe to divide
                    System.out.println("Result: " + (first / second)); // Divide and print the result
                }
                break; // Exit the switch block
            default: // Handle any operator other than +, -, *, /
                System.out.println("Invalid Operator"); // Print error message
                break; // Exit the switch block
        }

        scanner.close(); // Close the keyboard reader to free up memory
    }
}
