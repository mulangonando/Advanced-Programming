import Lecture4_interfaces_abstract_classes.*;// Importing all classes from the package
import java.util.Calendar;
import java.util.GregorianCalendar;// Importing necessary classes for date handling
public class Main {
    public static void main(String[] args) {

        Calendar date = new GregorianCalendar();

        // Create Bank Account
        BankAccount account =
                new BankAccount(1000);
        // Display Initial Balance
        System.out.println( "\nInitial Balance: " + account.getBalance()
        );
        /*case1 — DepositTransaction----- */

        DepositTransaction deposit = new DepositTransaction(
                        500,
                        date
                );

        deposit.apply(account);// Applying the deposit transaction to the account either deposit or withdrawal
        deposit.printTransactionDetails();

        System.out.println(
                "Balance After Deposit: "
                + account.getBalance()
        );
          /*
         case 2 — WithdrawalTransaction----------  */
        WithdrawalTransaction withdrawal =
                new WithdrawalTransaction(
                        300,
                        date
                );
        //use try catch block to handle potential InsufficientFundsException when applying the withdrawal transaction to the account
        try{
            withdrawal.apply(account);
            withdrawal.printTransactionDetails();
            System.out.println(
                    "Balance After Withdrawal: "
                    + account.getBalance()
            );

        }
        catch(InsufficientFundsException e){
            System.out.println(
                    "Exception: "
                    + e.getMessage()
            );
        }
    /*case  3 — Reverse Withdrawal-------- */
        boolean reversed =
                withdrawal.reverse();
        System.out.println(
                "\nWithdrawal Reversed: " + reversed);
        //code to  Display Balance After Reversal        
        System.out.println(
                "Balance After Reversal: "
                + account.getBalance()
        );
       /*---- TEST 4 — Exception Handling----------- */
        WithdrawalTransaction bigWithdrawal =
                new WithdrawalTransaction(
                        5000,
                        date
                );
        try{
            bigWithdrawal.apply(account);
        }
        catch(
                InsufficientFundsException e){

            System.out.println(
                    "\nException Test: "
                    + e.getMessage()
            );
        }
        /*-------TEST 5 — Overloaded apply() Partial Withdrawal Mode------ */

        WithdrawalTransaction partial = new WithdrawalTransaction(
                        2000,
                        date
                );

        partial.apply(account,true);
        /*------------------------  TEST 6 — Polymorphism Superclass Reference... */

        BaseTransaction bt;
        bt = new DepositTransaction(
                250,
                date
        );
        try{
            bt.apply(account);
        }
        catch(
                InsufficientFundsException e){

            System.out.println(
                    e.getMessage()
            );
        }

        bt.printTransactionDetails();

        System.out.println(
                "\nBalance After Polymorphic Deposit: "
                + account.getBalance()
        );

        /*-------- TEST 7 — Type Casting-------  */

        BaseTransaction baseRef =
                (BaseTransaction)
                        new WithdrawalTransaction(
                                100,
                                date
                        );
        try{
            baseRef.apply(account);
        }
        catch(
                InsufficientFundsException e){
            System.out.println(
                    e.getMessage()
            );
        }
        baseRef.printTransactionDetails();
        System.out.println(
                "Final Balance: "
                + account.getBalance()
        );
    }
}