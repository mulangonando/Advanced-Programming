package Lecture4_interfaces_abstract_classes;

import org.jetbrains.annotations.NotNull;

import java.util.Calendar;

/**
 * WithdrawalTransaction - A subclass of BaseTransaction that handles withdrawal operations.
 * Withdrawals CAN be reversed (unlike deposits which are irreversible).
 * Overrides the apply() method to subtract the transaction amount from the bank account balance.
 * Implements an overloaded apply() method with exception handling for insufficient funds.
 */
public class WithdrawalTransaction extends BaseTransaction {

    private double amountNotWithdrawn; // Tracks the amount that could not be withdrawn
    private BankAccount targetAccount;  // Reference to the bank account the transaction was applied to
    private boolean applied;            // Flag to track if the transaction has been applied

    /**
     * WithdrawalTransaction Constructor
     * @param amount the withdrawal amount as an integer
     * @param date Not null, the date of the transaction
     */
    public WithdrawalTransaction(int amount, @NotNull Calendar date) {
        super(amount, date);
        this.amountNotWithdrawn = 0;
        this.targetAccount = null;
        this.applied = false;
    }

    /**
     * Validates the withdrawal amount.
     * @param amt the amount to check
     * @return true if the amount is non-negative, false otherwise
     */
    private boolean checkWithdrawalAmount(int amt) {
        if (amt < 0) {
            return false;
        } else {
            return true;
        }
    }

    /**
     * getAmountNotWithdrawn() - Returns the amount that was not withdrawn
     * in cases where the balance was less than the requested withdrawal.
     * @return the shortfall amount
     */
    public double getAmountNotWithdrawn() {
        return amountNotWithdrawn;
    }

    /**
     * reverse() - Reverses the withdrawal transaction.
     * This method restores the balance in the BankAccount to its original amount
     * before the transaction was applied.
     * Withdrawals can be reversed (design assumption), while deposits cannot.
     * @return true if the reversal was successful, false if the transaction was never applied
     */
    public boolean reverse() {
        if (!applied || targetAccount == null) {
            System.out.println("Reversal Failed: Transaction was never applied to an account.");
            return false;
        }
        // Restore the withdrawn amount back to the account
        double amountActuallyWithdrawn = getAmount() - amountNotWithdrawn;
        double currentBalance = targetAccount.getBalance();
        targetAccount.setBalance(currentBalance + amountActuallyWithdrawn);
        System.out.println("Withdrawal Reversed Successfully. Balance Restored to: " + targetAccount.getBalance());
        applied = false; // Mark as no longer applied
        return true;
    }

    /**
     * printTransactionDetails() - Overrides BaseTransaction to print withdrawal-specific details.
     * Displays the type of transaction (Withdrawal) along with the transaction information.
     */
    @Override
    public void printTransactionDetails() {
        System.out.println("-------- Withdrawal Transaction Details --------");
        System.out.println("Transaction ID: \t" + getTransactionID());
        System.out.println("Withdrawal Amount: \t" + getAmount());
        System.out.println("Transaction Date: \t" + getDate().getTime());
        if (amountNotWithdrawn > 0) {
            System.out.println("Amount Not Withdrawn: \t" + amountNotWithdrawn);
        }
        System.out.println("-------------------------------------------------");
    }

    /**
     * apply() - Overrides BaseTransaction's apply() method.
     * Subtracts the withdrawal amount from the bank account's current balance.
     * Uses the 'throws' keyword to declare that InsufficientFundsException may be thrown
     * if the balance is less than the withdrawal amount.
     * This demonstrates method overriding and polymorphism (late binding).
     * @param ba the BankAccount to apply the withdrawal to
     * @throws InsufficientFundsException if the account balance is less than the withdrawal amount
     */
    @Override
    public void apply(BankAccount ba) throws InsufficientFundsException {
        double curr_balance = ba.getBalance();

        // Check if the balance covers the withdrawal amount
        if (curr_balance < getAmount()) {
            throw new InsufficientFundsException(
                "Insufficient funds! Balance: " + curr_balance + ", Withdrawal Amount: " + getAmount(),
                getAmount() - curr_balance
            );
        }

        double new_balance = curr_balance - getAmount();
        ba.setBalance(new_balance);
        this.targetAccount = ba;
        this.applied = true;
        System.out.println("Withdrawal Applied Successfully. New Balance: " + ba.getBalance());
    }

    /**
     * apply() - Overloaded apply method that handles insufficient funds gracefully.
     * This method not only checks if the balance covers the withdrawal amount, but also
     * checks if the balance is greater than 0. In the case where 0 < balance < withdrawal amount,
     * it withdraws all the available balance and keeps a record of the amount not withdrawn.
     *
     * Implements exception handling using try{...} catch{...} finally{...} block.
     *
     * @param ba the BankAccount to apply the withdrawal to
     * @param checkAvailable a flag to enable available-balance withdrawal mode
     */
    public void apply(BankAccount ba, boolean checkAvailable) {
        double curr_balance = ba.getBalance();

        try {
            // First check: is the balance sufficient for a full withdrawal?
            if (curr_balance < getAmount()) {
                throw new InsufficientFundsException(
                    "Insufficient funds for full withdrawal. Balance: " + curr_balance +
                    ", Requested: " + getAmount(),
                    getAmount() - curr_balance
                );
            }

            // Full withdrawal is possible
            double new_balance = curr_balance - getAmount();
            ba.setBalance(new_balance);
            this.targetAccount = ba;
            this.applied = true;
            this.amountNotWithdrawn = 0;
            System.out.println("Full Withdrawal Applied. New Balance: " + ba.getBalance());

        } catch (InsufficientFundsException e) {
            // Handle the case where 0 < balance < withdrawal amount
            System.out.println("Exception Caught: " + e.getMessage());

            if (checkAvailable && curr_balance > 0) {
                // Withdraw all available balance and record the shortfall
                this.amountNotWithdrawn = getAmount() - curr_balance;
                ba.setBalance(0);
                this.targetAccount = ba;
                this.applied = true;
                System.out.println("Partial Withdrawal Applied: Withdrew " + curr_balance +
                        " from available balance.");
                System.out.println("Amount Not Withdrawn: " + amountNotWithdrawn);
            } else {
                // Balance is 0 or negative, cannot withdraw anything
                this.amountNotWithdrawn = getAmount();
                System.out.println("Withdrawal Failed: No available funds in the account.");
            }

        } finally {
            // This block always executes regardless of whether an exception occurred
            System.out.println("Transaction Complete. Final Account Balance: " + ba.getBalance());
            printTransactionDetails();
        }
    }
}
