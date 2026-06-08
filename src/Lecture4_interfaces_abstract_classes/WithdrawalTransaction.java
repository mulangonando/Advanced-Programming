package Lecture4_interfaces_abstract_classes;

import org.jetbrains.annotations.NotNull;
import java.util.Calendar;

public class WithdrawalTransaction extends BaseTransaction {
    private BankAccount associatedAccount = null;
    private double actualWithdrawnAmount = 0.0;
    private double amountNotWithdrawn = 0.0;
    private boolean applied = false;
    private boolean reversed = false;

    public WithdrawalTransaction(int amount, @NotNull Calendar date) {
        super(amount, date);
    }

    private boolean checkWithdrawalAmount(int amt) {
        return amt >= 0;
    }

    /**
     * Method to reverse the transaction.
     * Restores the balance in the BankAccount object that the transaction
     * was initially applied to, to its original amount.
     * @return true if reversal was successful, false otherwise.
     */
    public boolean reverse() {
        if (applied && !reversed && associatedAccount != null) {
            double currentBalance = associatedAccount.getBalance();
            associatedAccount.setBalance(currentBalance + actualWithdrawnAmount);
            reversed = true;
            System.out.println("Withdrawal transaction reversed. Restored $" + actualWithdrawnAmount + " to the account.");
            return true;
        }
        System.out.println("Reversal failed. Either not applied yet, already reversed, or no associated account.");
        return false;
    }

    @Override
    public void printTransactionDetails() {
        System.out.println("--- Withdrawal Transaction ---");
        System.out.println("Transaction ID: " + getTransactionID());
        System.out.println("Transaction Date: " + getDate().getTime());
        System.out.println("Requested Amount: $" + getAmount());
        System.out.println("Actual Withdrawn: $" + actualWithdrawnAmount);
        System.out.println("Amount Not Withdrawn: $" + amountNotWithdrawn);
        System.out.println("Applied: " + applied + " | Reversed: " + reversed);
        System.out.println("------------------------------");
    }

    /**
     * Standard apply method.
     * Withdraws the transaction amount from the bank account.
     * Throws InsufficientFundsException if the balance is less than the requested amount.
     */
    @Override
    public void apply(BankAccount ba) throws InsufficientFundsException {
        if (!checkWithdrawalAmount((int) getAmount())) {
            throw new IllegalArgumentException("Withdrawal amount cannot be negative.");
        }
        
        double curr_balance = ba.getBalance();
        if (curr_balance < getAmount()) {
            throw new InsufficientFundsException("Insufficient funds. Balance: $" + curr_balance + ", Requested: $" + getAmount());
        }

        double new_balance = curr_balance - getAmount();
        ba.setBalance(new_balance);
        
        this.associatedAccount = ba;
        this.actualWithdrawnAmount = getAmount();
        this.amountNotWithdrawn = 0.0;
        this.applied = true;
    }

    /**
     * Overloaded apply method implementing partial withdrawal logic with try-catch-finally block.
     * If 0 < balance < withdrawal amount, it withdraws the entire balance and records the unwithdrawn amount.
     */
    public void apply(BankAccount ba, boolean allowPartial) {
        try {
            // Attempt normal withdrawal using the original apply(BankAccount) method
            apply(ba);
        } catch (InsufficientFundsException e) {
            if (allowPartial) {
                double curr_balance = ba.getBalance();
                if (curr_balance > 0) {
                    this.amountNotWithdrawn = getAmount() - curr_balance;
                    this.actualWithdrawnAmount = curr_balance;
                    ba.setBalance(0);
                    this.associatedAccount = ba;
                    this.applied = true;
                    System.out.println("Partial withdrawal executed. Withdrew available balance of $" + curr_balance + ". Unwithdrawn amount: $" + amountNotWithdrawn);
                } else {
                    System.out.println("Partial withdrawal failed: Account balance is $0 or negative.");
                    this.amountNotWithdrawn = getAmount();
                }
            } else {
                System.out.println("Withdrawal failed: " + e.getMessage());
                this.amountNotWithdrawn = getAmount();
            }
        } finally {
            System.out.println("Withdrawal transaction attempt finished. Account balance is now: $" + ba.getBalance());
        }
    }

    // Getters for status tracking
    public boolean isApplied() {
        return applied;
    }

    public boolean isReversed() {
        return reversed;
    }

    public double getAmountNotWithdrawn() {
        return amountNotWithdrawn;
    }

    public double getActualWithdrawnAmount() {
        return actualWithdrawnAmount;
    }
}
