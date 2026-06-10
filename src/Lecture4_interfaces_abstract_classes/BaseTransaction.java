package Lecture4_interfaces_abstract_classes;

import org.jetbrains.annotations.NotNull;

import java.util.Calendar;

/**
 * BaseTransaction - A concrete class that implements the TransactionInterface.
 * This class provides base implementations for all transaction-related methods.
 * Subclasses (DepositTransaction, WithdrawalTransaction) override the apply() method
 * to provide specific transaction behavior (polymorphism / late binding).
 */
public class BaseTransaction implements TransactionInterface {
    private final double amount;
    private final Calendar date;
    private final String transactionID;

    /**
     * BaseTransaction Constructor
     * @param amount the transaction amount as an integer
     * @param date Not null, must be a Calendar object
     * Initialises the fields/attributes of a transaction
     */
    public BaseTransaction(int amount, @NotNull Calendar date)  {
        this.amount = amount;
        this.date = (Calendar) date.clone();
        int uniq = (int) (Math.random() * 10000);
        transactionID = date.getTimeInMillis() + "-" + uniq;
    }

    /**
     * getAmount() - Method to get the transaction amount
     * @return the transaction amount as a double
     */
    public double getAmount() {
        return amount; // Value type, safe to return directly
    }

    /**
     * getDate() - Method to get the transaction date
     * @return a defensive copy of the Calendar date object
     */
    public Calendar getDate() {
        return (Calendar) date.clone(); // Defensive copying to preserve invariants
    }

    /**
     * getTransactionID() - Method to get a unique identifier for the transaction
     * @return the unique transaction ID string
     */
    public String getTransactionID(){
        return transactionID;
    }

    /**
     * printTransactionDetails() - Prints the details of this transaction.
     * Displays the transaction ID, amount, and date.
     */
    public void printTransactionDetails(){
        System.out.println("-------- Transaction Details --------");
        System.out.println("Transaction ID: \t" + getTransactionID());
        System.out.println("Transaction Amount: \t" + getAmount());
        System.out.println("Transaction Date: \t" + getDate().getTime());
        System.out.println("-------------------------------------");
    }

    /**
     * apply() - Applies this transaction on a BankAccount object.
     * The BaseTransaction implementation simply prints the transaction details
     * without modifying the bank account balance. This differs substantially from
     * the DepositTransaction (which adds to balance) and WithdrawalTransaction
     * (which subtracts from balance) implementations.
     * @param ba the BankAccount to apply the transaction to
     */
    public void apply(BankAccount ba) throws InsufficientFundsException {
        System.out.println("Base Transaction Applied.");
        printTransactionDetails();
        System.out.println("Account Balance: \t" + ba.getBalance());
        // BaseTransaction does NOT modify the balance — subclasses override this
    }
}
