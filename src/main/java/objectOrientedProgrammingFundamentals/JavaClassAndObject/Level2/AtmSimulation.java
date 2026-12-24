package objectOrientedProgrammingFundamentals.JavaClassAndObject.Level2;

/*
Level 2 - 2. Program to Simulate an ATM
Create a BankAccount class with attributes accountHolder, accountNumber, and balance. Add methods
for depositing money, withdrawing money (only if sufficient balance exists), and displaying balance.

Hint =>
Guard deposits and withdrawals against non-positive amounts and insufficient funds.

Explanation =>
Simulates basic ATM operations on an encapsulated BankAccount object with defensive checks.

* Author: Swara Bhavsar
* Date: 24-12-2026
*/
// Main container for ATM BankAccount simulation
public class AtmSimulation {
    // Encapsulated BankAccount model
    static class BankAccount {
        private String accountHolder; // Account owner name
        private String accountNumber; // Account identifier
        private double balance; // Current balance

        public BankAccount(String accountHolder, String accountNumber, double initialBalance) {
            this.accountHolder = accountHolder; // Assign holder
            this.accountNumber = accountNumber; // Assign number
            this.balance = Math.max(0.0, initialBalance); // Guard negative initial balance
        }

        public String getAccountHolder() { return accountHolder; } // Read holder
        public String getAccountNumber() { return accountNumber; } // Read number
        public double getBalance() { return balance; } // Read balance

        public boolean deposit(double amount) {
            if (amount <= 0.0) { // Reject non-positive deposit
                System.out.println("Invalid deposit amount."); // Report error
                return false; // Failed
            }
            balance += amount; // Credit balance
            return true; // Success
        }

        public boolean withdraw(double amount) {
            if (amount <= 0.0) { // Reject non-positive withdrawal
                System.out.println("Invalid withdrawal amount."); // Report error
                return false; // Failed
            }
            if (amount > balance) { // Insufficient funds check
                System.out.println("Insufficient balance for withdrawal."); // Report error
                return false; // Failed
            }
            balance -= amount; // Debit balance
            return true; // Success
        }

        public void displayBalance() {
            System.out.printf("Account (%s - %s) Balance: %.2f%n",
                    accountNumber, accountHolder, balance); // Print balance
        }
    }

    // Starting point where the program begins running
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Rohan Verma", "ACCT-8841", 5000.0); // Open account
        account.displayBalance(); // Initial balance
        account.deposit(1500.0); // Deposit funds
        account.withdraw(2200.0); // Withdraw funds
        account.withdraw(9000.0); // Attempt overdraft
        account.displayBalance(); // Final balance
    }
}
