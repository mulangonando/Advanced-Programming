package Lecture4_interfaces_abstract_classes;

import org.jetbrains.annotations.NotNull;
import java.util.Calendar;

/**
 * Concrete class DepositTransaction representing a deposit transaction.
 * Inherits from BaseTransaction.
 */
public class DepositTransaction extends BaseTransaction {

    /**
     * DepositTransaction Constructor.
     * @param amount the deposit amount.
     * @param date the transaction date.
     */
    public DepositTransaction(int amount, @NotNull Calendar date) {
        super(amount, date);
    }

    /**
     * Helper method to validate deposit amount.
     * @param amt the amount to check.
     * @return true if amount is positive, false otherwise.
     */
    private boolean checkDepositAmount(int amt) {
        return amt >= 0;
    }

    /**
     * Prints the details of the deposit transaction.
     */
    @Override
    public void printTransactionDetails() {
        System.out.println("--- Deposit Transaction Details ---");
        System.out.println("Transaction ID: " + getTransactionID());
        System.out.println("Date: " + getDate().getTime());
        System.out.println("Amount: $" + getAmount());
        System.out.println("------------------------------------");
    }

    /**
     * Applies the deposit transaction by adding the amount to the bank account's balance.
     * Overrides the apply method inherited from BaseTransaction.
     * @param ba the BankAccount to deposit to.
     */
    @Override
    public void apply(BankAccount ba) {
        if (!checkDepositAmount((int) getAmount())) {
            System.out.println("Deposit failed: Invalid amount.");
            return;
        }
        double curr_balance = ba.getBalance();
        double new_balance = curr_balance + getAmount();
        ba.setBalance(new_balance);
        System.out.println("Deposited $" + getAmount() + " successfully. New balance: $" + new_balance);
    }
}
