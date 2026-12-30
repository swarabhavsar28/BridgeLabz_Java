package objectOrientedProgrammingFundamentals.JavaConstructors.AccessModifiers;

/*
Access Modifiers - 3. Bank Account Management
BankAccount with public accountNumber, protected accountHolder, private balance; public
balance methods and SavingsAccount subclass.

Hint =>
Guard deposits/withdrawals and read protected accountHolder inside SavingsAccount.

Explanation =>
Combines inheritance visibility with safe balance mutation methods.

* Author: Swara Bhavsar
* Date: 26-12-2026
*/
public class BankAccountAccessDemo {
    static class BankAccount {
        public String accountNumber;
        protected String accountHolder;
        private double balance;

        public BankAccount(String accountNumber, String accountHolder, double balance) {
            this.accountNumber = accountNumber;
            this.accountHolder = accountHolder;
            this.balance = Math.max(0.0, balance);
        }

        public double getBalance() { return balance; }
        public void deposit(double amount) {
            if (amount > 0.0) balance += amount;
        }
        public boolean withdraw(double amount) {
            if (amount > 0.0 && amount <= balance) {
                balance -= amount;
                return true;
            }
            return false;
        }
    }

    static class SavingsAccount extends BankAccount {
        public SavingsAccount(String accountNumber, String accountHolder, double balance) {
            super(accountNumber, accountHolder, balance);
        }

        public void displayAccount() {
            System.out.printf("Acc: %s | Holder: %s | Balance: %.2f%n",
                    accountNumber, accountHolder, getBalance());
        }
    }

    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount("SB-101", "Kabir", 10000.0);
        sa.deposit(2500.0);
        sa.displayAccount();
    }
}