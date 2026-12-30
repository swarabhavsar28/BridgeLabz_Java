package objectOrientedProgrammingFundamentals.PolymorphismAndEncapsulation;

/*
4. Banking System
Abstract class BankAccount with SavingsAccount and CurrentAccount subclasses,
Loanable interface, encapsulation, and polymorphic interest calculations.

Hint =>
Keep deposit/withdraw concrete in BankAccount and compute interest polymorphically.

Explanation =>
Models account encapsulation, loan eligibility contracts, and dynamic interest computation.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
import java.util.List;

public class BankingSystemDemo {
    interface Loanable {
        void applyForLoan(double amount);
        double calculateLoanEligibility();
    }

    static abstract class BankAccount {
        private final String accountNumber;
        private String holderName;
        private double balance;

        public BankAccount(String accountNumber, String holderName, double balance) {
            this.accountNumber = accountNumber;
            this.holderName = holderName;
            this.balance = Math.max(0.0, balance);
        }

        public String getAccountNumber() { return accountNumber; }
        public String getHolderName() { return holderName; }
        public double getBalance() { return balance; }

        public void deposit(double amount) {
            if (amount > 0.0) {
                balance += amount;
            }
        }

        public boolean withdraw(double amount) {
            if (amount > 0.0 && amount <= balance) {
                balance -= amount;
                return true;
            }
            return false;
        }

        public abstract double calculateInterest();
    }

    static class SavingsAccount extends BankAccount implements Loanable {
        public SavingsAccount(String accountNumber, String holderName, double balance) {
            super(accountNumber, holderName, balance);
        }

        @Override
        public double calculateInterest() {
            return getBalance() * 0.04;
        }

        @Override
        public void applyForLoan(double amount) {
            System.out.printf("Savings loan request for %.2f (Eligible: %.2f)%n",
                    amount, calculateLoanEligibility());
        }

        @Override
        public double calculateLoanEligibility() {
            return getBalance() * 5.0;
        }
    }

    static class CurrentAccount extends BankAccount {
        public CurrentAccount(String accountNumber, String holderName, double balance) {
            super(accountNumber, holderName, balance);
        }

        @Override
        public double calculateInterest() {
            return getBalance() * 0.01;
        }
    }

    public static void main(String[] args) {
        List<BankAccount> accounts = List.of(
                new SavingsAccount("SA-101", "Swara", 50000.0),
                new CurrentAccount("CA-202", "BridgeLabz", 200000.0)
        );

        for (BankAccount acc : accounts) {
            System.out.printf("%s (%s): Balance=%.2f | Interest=%.2f%n",
                    acc.getHolderName(), acc.getAccountNumber(), acc.getBalance(), acc.calculateInterest());
            if (acc instanceof Loanable loanable) {
                loanable.applyForLoan(100000.0);
            }
        }
    }
}