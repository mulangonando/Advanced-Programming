package models;

import exceptions.InsufficientFundsException;

public class DepositTransaction extends BaseTransaction {
    public DepositTransaction(double amount) {
        super(amount);
    }

    @Override
    public void apply(BankAccount ba) throws InsufficientFundsException {
        super.apply(ba);
        ba.deposit(amount);
        System.out.println("Deposited " + amount + ". New balance: " + ba.getBalance());
    }

    @Override
    public boolean reverse(BankAccount ba) {
        System.out.println("Deposits cannot be reversed.");
        return false;
    }
}
