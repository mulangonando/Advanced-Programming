package models;

import interfaces.TransactionInterface;
import java.util.Calendar;
import java.util.UUID;

import exceptions.InsufficientFundsException;

public class BaseTransaction implements TransactionInterface {
    protected double amount;
    protected Calendar date;
    protected String transactionID;
    protected Double previousBalance;

    public BaseTransaction(double amount) {
        this.amount = amount;
        this.date = Calendar.getInstance();
        this.transactionID = UUID.randomUUID().toString();
    }

    @Override
    public double getAmount() {
        return amount;
    }

    @Override
    public Calendar getDate() {
        return date;
    }

    @Override
    public String getTransactionID() {
        return transactionID;
    }

    @Override
    public void printTransactionDetails() {
        System.out.println("Transaction ID: " + transactionID);
        System.out.println("Amount: " + amount);
        System.out.println("Date: " + date.getTime());
    }

    @Override
    public void apply(BankAccount ba) throws InsufficientFundsException {
        previousBalance = ba.getBalance();
    }

    @Override
    public boolean reverse(BankAccount ba) {
        System.out.println("This transaction type does not support reversal.");
        return false;
    }
}
