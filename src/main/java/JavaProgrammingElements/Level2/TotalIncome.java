package JavaProgrammingElements.Level2;

/*
Problem 6: Write a program to take salary and bonus
as user input and calculate the total income of a person.

Hint =>
1. Create a Scanner object to take user input.
2. Read the salary of the person.
3. Read the bonus amount.
4. Calculate income by adding salary and bonus.
5. Display the salary, bonus and total income.

* Author: Swara Bhavsar
* Date: 18.12.2026
*/
import java.util.Scanner;

// Create TotalIncome class to calculate the total income of a person
public class TotalIncome {
    public static void main(String[] args) {

        // Create Scanner object to take user input from keyboard
        Scanner input = new Scanner(System.in);

        // Create a double variable salary to store user input
        double salary;

        // Create a double variable bonus to store user input
        double bonus;

        // Take salary as user input
        System.out.print("Enter the salary: ");
        salary = input.nextDouble();

        // Take bonus as user input
        System.out.print("Enter the bonus: ");
        bonus = input.nextDouble();

        // Create a double variable income to calculate total income
        double income = salary + bonus;

        // Display the salary, bonus and total income
        System.out.println("The salary is INR " + salary +
                           " and bonus is INR " + bonus +
                           ". Hence Total Income is INR " + income);

        // Close the Scanner object
        input.close();
    }
}
