package Lecture4_interfaces_abstract_classes;

import org.jetbrains.annotations.NotNull;
import java.util.Calendar;

public class DepositTrasaction extends BaseTransaction {
    
    public DepositTrasaction(int amount, @NotNull Calendar date) {
        super(amount, date);
    }

    private boolean checkDepositAmount(int amt) {
        return amt >= 0;
    }

    @Override
    public void printTransactionDetails() {
        System.out.println("--- Deposit Transaction ---");
        System.out.println("Transaction ID: " + getTransactionID());
        System.out.println("Transaction Date: " + getDate().getTime());
        System.out.println("Deposit Amount: $" + getAmount());
        System.out.println("---------------------------");
    }

    @Override
    public void apply(BankAccount ba) throws InsufficientFundsException {
        if (!checkDepositAmount((int) getAmount())) {
            throw new IllegalArgumentException("Deposit amount cannot be negative.");
        }
        double curr_balance = ba.getBalance();
        double new_balance = curr_balance + getAmount();
        ba.setBalance(new_balance);
    }
}
