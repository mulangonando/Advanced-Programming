package Lecture4_interfaces_abstract_classes;

import org.jetbrains.annotations.NotNull;

import java.util.Calendar;

public class BaseTransaction implements TransactionInterface {
    private final double amount;
    private final Calendar date;
    private final String transactionID;

    public BaseTransaction(double amount, @NotNull Calendar date) {
        this.amount = amount;
        this.date = (Calendar) date.clone();
        int uniq = (int) (Math.random() * 10000);
        transactionID = date.getTimeInMillis() + "-" + uniq;
    }

    public double getAmount() {
        return amount;
    }

    public Calendar getDate() {
        return (Calendar) date.clone();
    }

    public String getTransactionID() {
        return transactionID;
    }

    public void printTransactionDetails() {
        System.out.println("Transaction Details:");
        System.out.println("  ID: " + getTransactionID());
        System.out.println("  Date: " + getDate().getTime());
        System.out.println("  Amount: " + getAmount());
        System.out.println("  Type: " + this.getClass().getSimpleName());
    }

    public void apply(BankAccount ba) throws InsufficientFundsException {
        if (ba == null) {
            throw new IllegalArgumentException("BankAccount cannot be null");
        }
        System.out.println("BaseTransaction.apply(): generic transaction does not change account balance.");
        printTransactionDetails();
    }
}
