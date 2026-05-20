package Lecture4_interfaces_abstract_classes;

import org.jetbrains.annotations.NotNull;

import java.util.Calendar;

public class WithdrawalTransaction extends BaseTransaction {

    // Tracks amount remaining after partial withdrawal
    private double amountNotWithdrawn = 0;

    // Tracks BankAccount where transaction was applied
    private BankAccount appliedAccount;

    // Prevents invalid/double reversals
    private boolean transactionApplied = false;


    public WithdrawalTransaction(int amount,
                                 @NotNull Calendar date) {

        super(amount, date);
    }


    // Checks withdrawal amount validity
    private boolean checkWithdrawalAmount(int amt) {
        return amt >= 0;
    }


    /*
     Assignment Q2:
     Reverse a withdrawal transaction.
     Restore original account balance.
     */
    public boolean reverse() {

        if(transactionApplied &&
                appliedAccount != null){

            double currBalance =
                    appliedAccount.getBalance();

            appliedAccount.setBalance(
                    currBalance + getAmount()
            );

            // mark transaction reversed
            transactionApplied = false;

            return true;
        }

        return false;
    }


    /*
     Print transaction details / receipt
     */
    public void printTransactionDetails(){

        System.out.println(
                "\nWithdrawal Transaction");

        System.out.println(
                "Transaction ID: "
                + getTransactionID());

        System.out.println(
                "Amount: "
                + getAmount());

        System.out.println(
                "Date: "
                + getDate().getTime());
    }


    /*
     Standard withdrawal operation.
     Uses throws keyword.
     */
    public void apply(BankAccount ba)
            throws InsufficientFundsException {

        double curr_balance =
                ba.getBalance();

        if(!checkWithdrawalAmount(
                (int)getAmount())){

            throw new
                    InsufficientFundsException(
                    "Invalid withdrawal amount."
            );
        }

        if(curr_balance < getAmount()){

            throw new
                    InsufficientFundsException(
                    "Insufficient account balance."
            );
        }

        double new_balance =
                curr_balance - getAmount();

        ba.setBalance(new_balance);

        appliedAccount = ba;

        transactionApplied = true;
    }


    /*
     Assignment Q3:     Overloaded apply().

     Available balance withdrawal mode.

     If:
     0 < balance < withdrawal amount

     withdraw all available funds and
     record remaining unpaid amount.
     */
    public void apply(BankAccount ba,
                      boolean availableBalanceMode){

        try{

            double curr_balance =
                    ba.getBalance();

            if(curr_balance <= 0){

                throw new
                        InsufficientFundsException(
                        "Account balance is zero."
                );
            }

            if(availableBalanceMode &&
                    curr_balance < getAmount()){

                amountNotWithdrawn =
                        getAmount()
                        - curr_balance;

                ba.setBalance(0);

                appliedAccount = ba;

                transactionApplied = true;

                System.out.println(
                        "Partial withdrawal completed."
                );

                System.out.println(
                        "Amount not withdrawn: "
                        + amountNotWithdrawn
                );
            }
            else{

                apply(ba);
            }

        }
        catch(
                InsufficientFundsException e){

            System.out.println(
                    "ERROR: "
                    + e.getMessage()
            );
        }
        finally{

            System.out.println(
                    "Withdrawal operation finished."
            );
        }
    }
}