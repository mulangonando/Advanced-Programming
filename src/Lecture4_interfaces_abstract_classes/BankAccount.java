/**
 * Represents a simple bank account with a balance.
 */
public class BankAccount {

    private double balance;
    private String accountID;

    public BankAccount(String accountID, double initialBalance) {
        this.accountID = accountID;
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountID() {
        return accountID;
    }

    /**
     * Credits (adds) an amount to the account balance.
     */
    public void credit(double amount) {
        this.balance += amount;
    }

    /**
     * Debits (subtracts) an amount from the account balance.
     */
    public void debit(double amount) {
        this.balance -= amount;
    }

    @Override
    public String toString() {
        return String.format("BankAccount[ID=%s, Balance=%.2f]", accountID, balance);
    }
}
