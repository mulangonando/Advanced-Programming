package models;

import exceptions.InsufficientFundsException;

public class WithdrawalTransaction extends BaseTransaction {
    private double notWithdrawnAmount = 0.0;

    public WithdrawalTransaction(double amount) {
        super(amount);
    }

    @Override
    public void apply(BankAccount ba) throws InsufficientFundsException {
        super.apply(ba);

        if (ba.getBalance() <= 0) {
            throw new InsufficientFundsException("Balance is zero or negative. Withdrawal not allowed.");
        }

        if (amount > ba.getBalance()) {
            throw new InsufficientFundsException("Insufficient funds for withdrawal. Balance: " + ba.getBalance());
        }

        ba.withdraw(amount);
        System.out.println("Withdrew " + amount + ". New balance: " + ba.getBalance());
    }

    public void apply(BankAccount ba, boolean allowPartial) throws InsufficientFundsException {
        super.apply(ba);

        try {
            if (allowPartial) {
                if (amount > ba.getBalance()) {
                    notWithdrawnAmount = amount - ba.getBalance();
                    amount = ba.getBalance();
                    ba.withdraw(amount);
                    System.out.println("Partial withdrawal of " + amount
                            + ". Remaining balance: 0. Unwithdrawn amount: " + notWithdrawnAmount);
                } else {
                    ba.withdraw(amount);
                    System.out.println("Withdrew " + amount + ". New balance: " + ba.getBalance());
                }
            } else {
                apply(ba);
            }
        } catch (InsufficientFundsException e) {
            System.err.println("Error during withdrawal: " + e.getMessage());
        } finally {
            System.out.println("Withdrawal transaction completed.");
        }
    }

    @Override
    public boolean reverse(BankAccount ba) {
        if (previousBalance != null) {
            double currentBalance = ba.getBalance();
            double restoredAmount = previousBalance - currentBalance;

            ba.deposit(restoredAmount);
            System.out.println("Withdrawal reversed. Balance restored to: " + previousBalance);
            return true;
        } else {
            System.out.println("Reversal failed: No previous balance recorded.");
            return false;
        }
    }
}
