package Lecture4_interfaces_abstract_classes;

import org.jetbrains.annotations.NotNull;

import java.util.Calendar;

public class WithdrawalTransaction extends BaseTransaction {
    private BankAccount appliedAccount;
    private double originalBalance;
    private double amountNotWithdrawn;

    public WithdrawalTransaction(int amount, @NotNull Calendar date) {
        super(amount, date);
    }

    private boolean isValidWithdrawalAmount() {
        return getAmount() >= 0;
    }

    @Override
    public void printTransactionDetails() {
        System.out.println("Withdrawal Transaction Details:");
        System.out.println("  ID: " + getTransactionID());
        System.out.println("  Date: " + getDate().getTime());
        System.out.println("  Amount: " + getAmount());
        System.out.println("  Amount not withdrawn: " + amountNotWithdrawn);
    }

    @Override
    public void apply(BankAccount ba) throws InsufficientFundsException {
        apply(ba, false);
    }

    public void apply(BankAccount ba, boolean allowPartial) throws InsufficientFundsException {
        if (ba == null) {
            throw new IllegalArgumentException("BankAccount cannot be null");
        }
        if (!isValidWithdrawalAmount()) {
            System.out.println("Withdrawal failed: amount must be non-negative. Amount: " + getAmount());
            return;
        }

        amountNotWithdrawn = 0;
        try {
            double currBalance = ba.getBalance();
            if (currBalance <= 0) {
                throw new InsufficientFundsException("No available balance for withdrawal. Current balance: " + currBalance);
            }

            originalBalance = currBalance;
            if (currBalance < getAmount()) {
                if (!allowPartial) {
                    throw new InsufficientFundsException("Insufficient funds for full withdrawal. Requested: " + getAmount() + ", available: " + currBalance);
                }
                amountNotWithdrawn = getAmount() - currBalance;
                ba.setBalance(0);
                appliedAccount = ba;
                System.out.println("Partial withdrawal processed. Amount withdrawn: " + currBalance + ", amount not withdrawn: " + amountNotWithdrawn);
            } else {
                ba.setBalance(currBalance - getAmount());
                appliedAccount = ba;
                System.out.println("WithdrawalTransaction applied: new balance = " + ba.getBalance());
            }
        } catch (InsufficientFundsException e) {
            System.out.println("Withdrawal error: " + e.getMessage());
            throw e;
        } finally {
            System.out.println("Withdrawal apply() completed. Account balance after operation: " + ba.getBalance());
        }
    }

    public boolean reverse() {
        if (appliedAccount == null) {
            System.out.println("No withdrawal to reverse.");
            return false;
        }
        appliedAccount.setBalance(originalBalance);
        System.out.println("Withdrawal reversed. Restored balance to " + originalBalance);
        return true;
    }
}

