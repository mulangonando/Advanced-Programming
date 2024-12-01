package interfaces;

import java.util.Calendar;

import exceptions.InsufficientFundsException;

public interface TransactionInterface {
    double getAmount();

    Calendar getDate();

    String getTransactionID();

    void printTransactionDetails();

    void apply(models.BankAccount ba) throws InsufficientFundsException;

    boolean reverse(models.BankAccount ba);
}
