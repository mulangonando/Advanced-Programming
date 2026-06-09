package Lecture4_interfaces_abstract_classes;

import org.jetbrains.annotations.NotNull;
import java.util.Calendar;

/**
 * Concrete class BaseTransaction representing a general financial transaction.
 * Implements the TransactionInterface.
 */
public class BaseTransaction implements TransactionInterface {
    private final int amount;
    private final Calendar date;
    private final String transactionID;

    /**
     * BaseTransaction Constructor.
     * @param amount the transaction amount as an integer.
     * @param date: Not null, and must be a Calendar object.
     * Initializes the fields of a transaction and generates a unique ID.
     */
    public BaseTransaction(int amount, @NotNull Calendar date)  {
        this.amount = amount;
        this.date = (Calendar) date.clone();
        // Correcting the precedence issue: (int) Math.random() is always 0.
        // We cast to int after multiplying by 10000.
        int uniq = (int) (Math.random() * 10000);
        this.transactionID = date.toString() + uniq;
    }

    /**
     * getAmount()
     * @return the transaction amount as a double.
     */
    @Override
    public double getAmount() {
        return amount; // Value type, safe to return directly
    }

    /**
     * getDate()
     * @return a defensive clone of the transaction date Calendar object.
     */
    @Override
    public Calendar getDate() {
        return (Calendar) date.clone(); // Defensive copying
    }

    /**
     * getTransactionID()
     * @return the unique transaction identifier.
     */
    @Override
    public String getTransactionID() {
        return transactionID;
    }

    /**
     * Prints the details of the transaction.
     */
    public void printTransactionDetails() {
        System.out.println("--- Generic Transaction Details ---");
        System.out.println("Transaction ID: " + getTransactionID());
        System.out.println("Date: " + getDate().getTime());
        System.out.println("Amount: $" + getAmount());
        System.out.println("------------------------------------");
    }

    /**
     * Applies the transaction on the BankAccount object.
     * Declares that it can throw InsufficientFundsException.
     * This generic implementation differs substantially from Deposit/Withdrawal subclasses.
     * @param ba the BankAccount to apply the transaction to.
     * @throws InsufficientFundsException if balance is insufficient (not thrown by this base class).
     */
    public void apply(BankAccount ba) throws InsufficientFundsException {
        System.out.println("Applying BaseTransaction: Generic transaction applied. No balance changes made.");
    }
}
