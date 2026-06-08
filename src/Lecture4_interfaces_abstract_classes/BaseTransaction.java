package Lecture4_interfaces_abstract_classes;

import org.jetbrains.annotations.NotNull;
import java.util.Calendar;

public class BaseTransaction implements TransactionInterface {
    private final int amount;
    private final Calendar date;
    private final String transactionID;

    /**
     * BaseTransaction Constructor
     * @param amount an integer
     * @param date: Not null, and must be a Calendar object
     * Initializes the fields, attributes of a transaction
     */
    public BaseTransaction(int amount, @NotNull Calendar date)  {
        this.amount = amount;
        this.date = (Calendar) date.clone();
        int uniq = (int) (Math.random() * 10000);
        this.transactionID = date.toString() + uniq;
    }

    /**
     * getAmount()
     * @return double representation of the amount
     */
    @Override
    public double getAmount() {
        return (double) amount;
    }

    /**
     * getDate()
     * @return Calendar Object (defensively copied)
     */
    @Override
    public Calendar getDate() {
        return (Calendar) date.clone();
    }

    /**
     * getTransactionID()
     * @return Unique identifier string for the transaction
     */
    @Override
    public String getTransactionID() {
        return transactionID;
    }

    /**
     * printTransactionDetails()
     * Prints out the details of this base transaction.
     */
    public void printTransactionDetails() {
        System.out.println("--- Transaction Receipt ---");
        System.out.println("Transaction ID: " + getTransactionID());
        System.out.println("Transaction Date: " + getDate().getTime());
        System.out.println("Transaction Amount: $" + getAmount());
        System.out.println("---------------------------");
    }

    /**
     * apply(BankAccount ba)
     * Applies the transaction on the bank account.
     * Overridden in subclasses to perform specific withdrawal/deposit logic.
     */
    public void apply(BankAccount ba) throws InsufficientFundsException {
        System.out.println("BaseTransaction applied: no financial adjustments made to account.");
    }
}
