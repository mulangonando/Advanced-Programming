package main;

import models.*;
import exceptions.InsufficientFundsException;

public class TransactionTest {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000);

        DepositTransaction deposit = new DepositTransaction(500);
        try {
            deposit.apply(account);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        WithdrawalTransaction withdrawal = new WithdrawalTransaction(300);
        try {
            withdrawal.apply(account);
        } catch (InsufficientFundsException e) {
            System.err.println(e.getMessage());
        }

        WithdrawalTransaction largeWithdrawal = new WithdrawalTransaction(2000);
        ;

        try {
            largeWithdrawal.apply(account);
        } catch (InsufficientFundsException e) {
            System.err.println(e.getMessage());
        }

        System.out.println("Final Account Balance: " + account.getBalance());

        BaseTransaction baseDeposit = deposit;
        BaseTransaction baseWithdrawal = withdrawal;

        baseDeposit.printTransactionDetails();
        baseWithdrawal.printTransactionDetails();
    }
}
