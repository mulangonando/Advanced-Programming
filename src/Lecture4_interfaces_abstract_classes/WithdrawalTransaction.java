package Lecture4_interfaces_abstract_classes;

import org.jetbrains.annotations.NotNull;
import java.util.Calendar;

/**
 * Concrete class WithdrawalTransaction representing a withdrawal transaction.
 * Inherits from BaseTransaction.
 */
public class WithdrawalTransaction extends BaseTransaction {
    // State-tracking fields for reversal and partial withdrawals
    private BankAccount appliedAccount = null;
    private double withdrawnAmount = 0.0;
    private boolean isApplied = false;
    private boolean isReversed = false;
    private double amountNotWithdrawn = 0.0;

    /**
     * WithdrawalTransaction Constructor.
     * @param amount the withdrawal amount.
     * @param date the transaction date.
     */
    public WithdrawalTransaction(int amount, @NotNull Calendar date) {
        super(amount, date);
    }

    /**
     * Helper method to validate deposit/withdrawal amount check.
     * @param amt the amount to check.
     * @return true if amount is positive, false otherwise.
     */
    private boolean checkDepositAmount(int amt) {
        return amt >= 0;
    }

    /**
     * Prints the details of the withdrawal transaction.
     */
    @Override
    public void printTransactionDetails() {
        System.out.println("--- Withdrawal Transaction Details ---");
        System.out.println("Transaction ID: " + getTransactionID());
        System.out.println("Date: " + getDate().getTime());
        System.out.println("Amount: $" + getAmount());
        System.out.println("Status: " + (isApplied ? (isReversed ? "Reversed" : "Applied") : "Not Applied"));
        if (isApplied) {
            System.out.println("  Actually Withdrawn: $" + withdrawnAmount);
        }
        if (amountNotWithdrawn > 0) {
            System.out.println("  Amount Not Withdrawn (Unpaid): $" + amountNotWithdrawn);
        }
        System.out.println("---------------------------------------");
    }

    /**
     * Applies the withdrawal transaction on a BankAccount.
     * Overrides the BaseTransaction apply method.
     * @param ba the BankAccount to withdraw from.
     * @throws InsufficientFundsException if the account balance is less than the withdrawal amount.
     */
    @Override
    public void apply(BankAccount ba) throws InsufficientFundsException {
        double curr_balance = ba.getBalance();
        if (curr_balance < getAmount()) {
            throw new InsufficientFundsException("Insufficient funds: Account balance is $" + curr_balance + ", but tried to withdraw $" + getAmount());
        }
        double new_balance = curr_balance - getAmount();
        ba.setBalance(new_balance);

        this.appliedAccount = ba;
        this.withdrawnAmount = getAmount();
        this.isApplied = true;
        this.isReversed = false;
        this.amountNotWithdrawn = 0.0;
        System.out.println("Withdrew $" + getAmount() + " successfully. New balance: $" + new_balance);
    }

    /**
     * Overloaded apply method that handles partial withdrawal.
     * If partial is true, and the balance is insufficient but > 0, it withdraws all remaining balance.
     * Uses try-catch-finally block to handle InsufficientFundsException.
     * @param ba the BankAccount to withdraw from.
     * @param partial true to allow partial withdrawal of remaining balance.
     */
    public void apply(BankAccount ba, boolean partial) {
        if (partial) {
            try {
                // Attempt standard withdrawal
                apply(ba);
            } catch (InsufficientFundsException e) {
                System.out.println("Standard withdrawal failed during partial attempt: " + e.getMessage());
                double currentBalance = ba.getBalance();
                // Check if 0 < balance < withdrawal amount
                if (currentBalance > 0 && currentBalance < getAmount()) {
                    double originalBalance = currentBalance;
                    ba.setBalance(0.0);

                    this.appliedAccount = ba;
                    this.withdrawnAmount = originalBalance;
                    this.isApplied = true;
                    this.isReversed = false;
                    this.amountNotWithdrawn = getAmount() - originalBalance;

                    System.out.println("Partial withdrawal applied. Withdrew remaining balance of $" + originalBalance + 
                                       ". Amount not withdrawn: $" + amountNotWithdrawn);
                } else {
                    System.out.println("Partial withdrawal failed: Account balance is $" + currentBalance + 
                                       ". Cannot perform withdrawal of $" + getAmount());
                }
            } finally {
                System.out.println("Finished partial withdrawal execution. Current account balance: $" + ba.getBalance());
            }
        } else {
            try {
                apply(ba);
            } catch (InsufficientFundsException e) {
                System.out.println("Standard withdrawal failed: " + e.getMessage());
            } finally {
                System.out.println("Finished standard withdrawal execution. Current account balance: $" + ba.getBalance());
            }
        }
    }

    /**
     * Reverses the withdrawal transaction.
     * Restores the balance of the BankAccount it was applied to to its original amount.
     * @return true if reversal was successful, false otherwise.
     */
    public boolean reverse() {
        if (!isApplied) {
            System.out.println("Reversal failed: Transaction was not successfully applied.");
            return false;
        }
        if (isReversed) {
            System.out.println("Reversal failed: Transaction has already been reversed.");
            return false;
        }
        if (appliedAccount == null) {
            System.out.println("Reversal failed: No associated bank account found.");
            return false;
        }
        double currentBalance = appliedAccount.getBalance();
        appliedAccount.setBalance(currentBalance + withdrawnAmount);
        isReversed = true;
        System.out.println("Withdrawal transaction reversed successfully. Restored $" + withdrawnAmount + " to the account.");
        return true;
    }

    // Getters for status monitoring
    public BankAccount getAppliedAccount() {
        return appliedAccount;
    }

    public double getWithdrawnAmount() {
        return withdrawnAmount;
    }

    public boolean isApplied() {
        return isApplied;
    }

    public boolean isReversed() {
        return isReversed;
    }

    public double getAmountNotWithdrawn() {
        return amountNotWithdrawn;
    }
}
