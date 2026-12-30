package objectOrientedProgrammingFundamentals.Inheritance;

/*
Hierarchical Inheritance - Sample Problem 1: Bank Account Types
BankAccount superclass extended by SavingsAccount, CheckingAccount, and FixedDepositAccount,
each implementing displayAccountType().

Hint =>
Keep shared accountNumber and balance in BankAccount and unique terms in each subclass.

Explanation =>
Demonstrates hierarchical inheritance where multiple sibling subclasses share one parent.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
public class BankAccountHierarchy {
    static class BankAccount {
        private String accountNumber;
        private double balance;

        public BankAccount(String accountNumber, double balance) {
            this.accountNumber = accountNumber;
            this.balance = Math.max(0.0, balance);
        }

        public String getAccountNumber() { return accountNumber; }
        public double getBalance() { return balance; }

        public void displayAccountType() {
            System.out.println("Generic Bank Account");
        }
    }

    static class SavingsAccount extends BankAccount {
        private double interestRate;

        public SavingsAccount(String accountNumber, double balance, double interestRate) {
            super(accountNumber, balance);
            this.interestRate = interestRate;
        }

        @Override
        public void displayAccountType() {
            System.out.printf("SavingsAccount [%s] | Balance: %.2f | Interest Rate: %.2f%%%n",
                    getAccountNumber(), getBalance(), interestRate);
        }
    }

    static class CheckingAccount extends BankAccount {
        private double withdrawalLimit;

        public CheckingAccount(String accountNumber, double balance, double withdrawalLimit) {
            super(accountNumber, balance);
            this.withdrawalLimit = withdrawalLimit;
        }

        @Override
        public void displayAccountType() {
            System.out.printf("CheckingAccount [%s] | Balance: %.2f | Withdrawal Limit: %.2f%n",
                    getAccountNumber(), getBalance(), withdrawalLimit);
        }
    }

    static class FixedDepositAccount extends BankAccount {
        private int lockInMonths;

        public FixedDepositAccount(String accountNumber, double balance, int lockInMonths) {
            super(accountNumber, balance);
            this.lockInMonths = lockInMonths;
        }

        @Override
        public void displayAccountType() {
            System.out.printf("FixedDepositAccount [%s] | Balance: %.2f | Lock-in: %d months%n",
                    getAccountNumber(), getBalance(), lockInMonths);
        }
    }

    public static void main(String[] args) {
        BankAccount[] accounts = {
                new SavingsAccount("SA-101", 25000.0, 4.5),
                new CheckingAccount("CA-202", 40000.0, 15000.0),
                new FixedDepositAccount("FD-303", 100000.0, 12)
        };

        for (BankAccount acc : accounts) {
            acc.displayAccountType();
        }
    }
}
