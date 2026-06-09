package Lecture4_interfaces_abstract_classes;

import org.jetbrains.annotations.NotNull;
import java.util.Calendar;

public abstract class BaseTransaction implements TransactionInterface {
    private final int amount;
    private final Calendar date;
    private final String transactionID;

    public BaseTransaction(int amount, @NotNull Calendar date)  {
        this.amount = amount;
        this.date = (Calendar) date.clone();
        int uniq = (int) (Math.random() * 10000);
        transactionID = date.toString() + uniq;
    }

    public double getAmount() {
        return amount; 
    }

    public Calendar getDate() {
        return (Calendar) date.clone(); 
    }

    public String getTransactionID(){
        return transactionID;
    }

    public void printTransactionDetails() {
        System.out.println("--- Transaction Details ---");
        System.out.println("Transaction ID: " + getTransactionID());
        System.out.println("Date: " + getDate().getTime());
        System.out.println("Amount: " + getAmount());
    }

    // Added 'throws InsufficientFundsException' so subclasses can throw it
    public void apply(BankAccount ba) throws InsufficientFundsException {
        System.out.println("Base transaction of " + getAmount() + " processed on account. No balance changes made.");
    }
}