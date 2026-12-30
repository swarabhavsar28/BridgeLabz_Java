package objectOrientedProgrammingFundamentals.StaticFinalKeywords;

/*
Sample Program 1: Bank Account System
Demonstrate static bankName & getTotalAccounts(), this for constructor initialization,
final accountNumber, and instanceof check before displaying details.

Hint =>
Track totalAccounts in a static counter, keep accountNumber final, and guard display with
object instanceof BankAccount.

Explanation =>
Models a BankAccount with shared bank metadata, immutable account number, safe
instanceof printing, and a demo main method.

* Author: Swara Bhavsar
* Date: 29-12-2026
*/
public class BankAccountSystemDemo {
    static class BankAccount {
        private static String bankName = "State Bank of India";
        private static int totalAccounts = 0;

        private final String accountNumber;
        private String accountHolderName;
        private double balance;

        public BankAccount(String accountHolderName, String accountNumber, double balance) {
            this.accountHolderName = accountHolderName;
            this.accountNumber = accountNumber;
            this.balance = Math.max(0.0, balance);
            totalAccounts++;
        }

        public static int getTotalAccounts() {
            return totalAccounts;
        }

        public static void displayIfAccount(Object candidate) {
            if (candidate instanceof BankAccount account) {
                System.out.printf("[%s] Holder: %s | Acc#: %s | Balance: %.2f%n",
                        bankName, account.accountHolderName, account.accountNumber, account.balance);
            } else {
                System.out.println("Object is not a BankAccount instance.");
            }
        }
    }

    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("Aarav", "SB-1001", 12500.0);
        BankAccount.displayIfAccount(acc1);
        BankAccount.displayIfAccount("Not an account");
        System.out.println("Total Accounts: " + BankAccount.getTotalAccounts());
    }
}
