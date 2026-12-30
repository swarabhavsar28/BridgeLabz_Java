package objectOrientedProgrammingFundamentals.ObjectModeling;

/*
Assisted Problem 2: Bank and Account Holders (Association)
Model Bank and Customer association with openAccount() on Bank and viewBalance() on Customer.

Hint =>
Link accounts to both a Bank and a Customer so a customer can hold multiple accounts.

Explanation =>
Demonstrates bidirectional/many-to-many association and inter-object communication.

* Author: Swara Bhavsar
* Date: 30-12-2026
*/
import java.util.ArrayList;
import java.util.List;

public class BankAssociation {
    static class BankAccount {
        private final String accountNumber;
        private final Bank bank;
        private final Customer customer;
        private double balance;

        public BankAccount(String accountNumber, Bank bank, Customer customer, double initialDeposit) {
            this.accountNumber = accountNumber;
            this.bank = bank;
            this.customer = customer;
            this.balance = Math.max(0.0, initialDeposit);
        }

        public String getAccountNumber() { return accountNumber; }
        public Bank getBank() { return bank; }
        public Customer getCustomer() { return customer; }
        public double getBalance() { return balance; }
    }

    static class Customer {
        private final String name;
        private final List<BankAccount> accounts = new ArrayList<>();

        public Customer(String name) {
            this.name = name;
        }

        public String getName() { return name; }

        public void linkAccount(BankAccount account) {
            if (account != null && !accounts.contains(account)) {
                accounts.add(account);
            }
        }

        public void viewBalance() {
            System.out.println("Accounts for " + name + ":");
            for (BankAccount acc : accounts) {
                System.out.printf("  - [%s] %s: %.2f%n",
                        acc.getBank().getName(), acc.getAccountNumber(), acc.getBalance());
            }
        }
    }

    static class Bank {
        private final String name;
        private final List<BankAccount> accounts = new ArrayList<>();
        private int sequence = 1000;

        public Bank(String name) {
            this.name = name;
        }

        public String getName() { return name; }

        public BankAccount openAccount(Customer customer, double initialDeposit) {
            String acctNum = "AC-" + (++sequence);
            BankAccount account = new BankAccount(acctNum, this, customer, initialDeposit);
            accounts.add(account);
            customer.linkAccount(account);
            return account;
        }
    }

    public static void main(String[] args) {
        Bank hdfc = new Bank("HDFC Bank");
        Customer swara = new Customer("Swara");

        hdfc.openAccount(swara, 15000.0);
        hdfc.openAccount(swara, 42000.0);
        swara.viewBalance();
    }
}