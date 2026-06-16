package Lecture4_interfaces_abstract_classes;

import org.jetbrains.annotations.NotNull;

import java.util.Calendar;

public class DepositTrasaction extends BaseTransaction {
    public DepositTrasaction(int amount, @NotNull Calendar date){
        super(amount, date);
    }

    private boolean isValidDepositAmount() {
        return getAmount() >= 0;
    }

    @Override
    public void printTransactionDetails() {
        System.out.println("Deposit Transaction Details:");
        System.out.println("  ID: " + getTransactionID());
        System.out.println("  Date: " + getDate().getTime());
        System.out.println("  Amount: " + getAmount());
    }

    @Override
    public void apply(BankAccount ba) {
        if (ba == null) {
            throw new IllegalArgumentException("BankAccount cannot be null");
        }
        if (!isValidDepositAmount()) {
            System.out.println("Deposit failed: amount must be non-negative. Amount: " + getAmount());
            return;
        }
        double newBalance = ba.getBalance() + getAmount();
        ba.setBalance(newBalance);
        System.out.println("DepositTransaction applied: new balance = " + newBalance);
    }
}
