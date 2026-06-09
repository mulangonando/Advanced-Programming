import Lecture1_adt.*; // Import all classes from Lecture1_adt package to be used in this client code
import Lecture4_interfaces_abstract_classes.*;

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
/*
* Client Code for accessing the Lecture1_adt.TransactionInterface.java module
 */
public class Main {

    public static void testTransaction1() {
        Calendar d1 = new GregorianCalendar(); // d1 is an Object [Objects are Reference types]
        Lecture1_adt.Transaction1 t1 = new Lecture1_adt.Transaction1(1000, d1); // amount and d1 are arguments

        System.out.println(t1.toString());
        System.out.println("Lecture1_adt.TransactionInterface Amount: \t " + t1.amount);
        System.out.println("Lecture1_adt.TransactionInterface Date: \t " + t1.date);

        // Please note that the Client Codes can access the data in the class directly through the dot operator
        // This kind of exposure is a threat to both the Representation Independence and Preservation of Invariants
    }


    /** @return a transaction of same amount as t, one month later
     * This is a PRODUCER of the class Lecture1_adt.Transaction2
     * This code will help demostrate the Design exposures still present in transaction2 class
     * */

    public static Transaction2 makeNextPayment(Transaction2 t) {
        Calendar d =  t.getDate();
        d.add(Calendar.MONTH, 1);
        return new Transaction2(t.getAmount(), d);
    }

    /*
    Testing Transaction2 class
     */
    public static void testTransaction2() {

        Calendar d1 = new GregorianCalendar();

        Lecture1_adt.Transaction2 t = new Lecture1_adt.Transaction2(1000, d1);

        Lecture1_adt.Transaction2 modified_t = makeNextPayment(t);

        System.out.println("\n\nState of the Object T1 After Client Code Tried to Change the Amount");
        System.out.println("Lecture1_adt.TransactionInterface Amount: \t "+modified_t.getAmount());
        System.out.println("Lecture1_adt.TransactionInterface Date: \t "+modified_t.getDate().getTime());

        System.out.println("\n\nHow does T2 Look Like?????");
        System.out.println("Lecture1_adt.TransactionInterface Amount: \t "+modified_t.getAmount());
        System.out.println("Lecture1_adt.TransactionInterface Date: \t "+modified_t.getDate().getTime());

        /* Please note that Although we have solved the problem of Transaction1
        * And client code can no longer use the dot (.) operator to directly access the data
        * There is still some exposure especially if we pass an object of a previous Transaction2 to create a new Transaction2 object
         */

    }


    /** @return a list of 12 monthly payments of identical amounts
     * This code will help demostrate the Design exposures still present in transaction3 class
     * */
    public static List<Transaction3> makeYearOfPayments (int amount) throws NullPointerException {

        List<Transaction3> listOfTransaction3s = new ArrayList<Transaction3>();
        Calendar date = new GregorianCalendar(2024, Calendar.JANUARY, 3);


        for (int i = 0; i < 12; i++) {
            listOfTransaction3s.add(new Transaction3(amount, date));
            date.add(Calendar.MONTH, 1);
        }
        return listOfTransaction3s;
    }

    /*
    Testing Transaction3 class
     */
    public static void testTransaction3() {

        List<Transaction3> allPaymentsIn2024 = makeYearOfPayments(1000);

        for (Transaction3 t3 : allPaymentsIn2024) {

            // Display all the 12 Transactions
            for (Transaction3 transact : allPaymentsIn2024) {
                System.out.println("\n\n  ::::::::::::::::::::::::::::::::::::::::::::\n");
                System.out.println("Lecture1_adt.TransactionInterface Amount: \t "+transact.getAmount());
                System.out.println("Lecture1_adt.TransactionInterface Date: \t "+transact.getDate().getTime());
            }
        }

        /* Please Check all the 12 transactions displayed and hwo their dates look like
         * Note that Although Transaction3 class resolves to an extent the exposure in Transaction2 class
         * There is still some exposure especially if we pass an object of a previous Transaction3 to create a
         * new Transaction3 object
         */
    }


    /** @return a list of 12 monthly payments of identical amounts
     * This code Show that by judicious copying and defensive programming we eliminate the exposure in Transaction3
     * As defined in the constructor of Transaction4 class
     * */

    public static List<Transaction4> makeYearOfPaymentsFinal (int amount) throws NullPointerException {

        List<Transaction4> listOfTransaction4s = new ArrayList<Transaction4>();
        Calendar date = new GregorianCalendar(2024, Calendar.JANUARY, 3);


        for (int i = 0; i < 12; i++) {
            listOfTransaction4s.add(new Transaction4(amount, date));
            date.add(Calendar.MONTH, 1);
        }
        return listOfTransaction4s;
    }

    /*
    Testing Transaction3 class
     */
    public static void testTransaction4() {

        /*
         * Call the function to make all the Twelve transaction in a year of our business
         */

        List<Transaction4> transactionsIn2024 = makeYearOfPaymentsFinal(1200);

        // Display all the 12 Transactions
        for (Transaction4 transact : transactionsIn2024) {
            System.out.println("\n\n  ::::::::::::::::::::::::::::::::::::::::::::\n");
            System.out.println("Lecture1_adt.TransactionInterface Amount: \t "+transact.getAmount());
            System.out.println("Lecture1_adt.TransactionInterface Date: \t "+transact.getDate().getTime());
        }

        // Please Take a look at all the 12 transaction now and compare with the outputs of the Transaction3 class
    }


    public static void testLecture4Transactions() {
        System.out.println("\n==================================================");
        System.out.println("         TESTING LECTURE 4 TRANSACTIONS           ");
        System.out.println("==================================================");

        // 1. Create a BankAccount with a starting balance
        BankAccount account = new BankAccount(500.0);
        System.out.println("Created BankAccount with initial balance: $" + account.getBalance());

        // 2. Test DepositTransaction
        Calendar d1 = new GregorianCalendar(2026, Calendar.JUNE, 9);
        DepositTransaction deposit = new DepositTransaction(200, d1);
        System.out.println("\nApplying Deposit of $200...");
        deposit.apply(account);
        deposit.printTransactionDetails();

        // 3. Test WithdrawalTransaction (Successful Standard Withdrawal)
        Calendar d2 = new GregorianCalendar(2026, Calendar.JUNE, 9);
        WithdrawalTransaction withdrawal1 = new WithdrawalTransaction(150, d2);
        System.out.println("\nApplying Withdrawal of $150 (standard)...");
        try {
            withdrawal1.apply(account);
        } catch (InsufficientFundsException e) {
            System.out.println("Caught Expected Exception: " + e.getMessage());
        }
        withdrawal1.printTransactionDetails();

        // 4. Test Reversal of WithdrawalTransaction
        System.out.println("\nReversing the $150 Withdrawal...");
        withdrawal1.reverse();
        System.out.println("Balance after reversal: $" + account.getBalance());

        // Try to reverse again to check idempotency/prevention of double reversal
        System.out.println("Attempting to reverse the withdrawal again...");
        withdrawal1.reverse();

        // 5. Test WithdrawalTransaction (Insufficient Funds - Exception Thrown)
        WithdrawalTransaction withdrawalTooBig = new WithdrawalTransaction(1000, d2);
        System.out.println("\nApplying Withdrawal of $1000 (exceeds balance)...");
        try {
            withdrawalTooBig.apply(account);
        } catch (InsufficientFundsException e) {
            System.out.println("Caught Expected Exception for insufficient funds: " + e.getMessage());
        }
        withdrawalTooBig.printTransactionDetails();

        // 6. Test Overloaded apply() for partial withdrawal (when 0 < balance < withdrawal)
        // Set balance to a value less than withdrawal amount but greater than 0
        account.setBalance(300.0);
        System.out.println("\nSet account balance to: $" + account.getBalance());
        WithdrawalTransaction withdrawalPartial = new WithdrawalTransaction(500, d2);
        System.out.println("Applying Withdrawal of $500 with partial option allowed...");
        withdrawalPartial.apply(account, true);
        withdrawalPartial.printTransactionDetails();

        // Reverse the partial withdrawal to verify restoring exact withdrawn amount
        System.out.println("\nReversing the partial withdrawal...");
        withdrawalPartial.reverse();
        System.out.println("Balance after partial reversal: $" + account.getBalance());

        // 7. Test polymorphism and early/late binding
        System.out.println("\n--- Testing Polymorphism and Dynamic Binding ---");
        
        // Map subclass objects to the BaseTransaction reference
        BaseTransaction baseRef1 = deposit;
        BaseTransaction baseRef2 = withdrawalTooBig;
        
        System.out.println("1) Casting DepositTransaction to BaseTransaction reference:");
        try {
            baseRef1.apply(account); // Late binding calls DepositTransaction.apply()
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        System.out.println("\n2) Casting WithdrawalTransaction to BaseTransaction reference (throws exception):");
        try {
            baseRef2.apply(account); // Late binding calls WithdrawalTransaction.apply()
        } catch (InsufficientFundsException e) {
            System.out.println("Caught exception via polymorphic BaseTransaction reference call: " + e.getMessage());
        }

        // Test calling BaseTransaction's own apply()
        BaseTransaction baseTx = new BaseTransaction(100, d2);
        System.out.println("\n3) Direct execution of BaseTransaction.apply():");
        try {
            baseTx.apply(account); // Early binding calls BaseTransaction.apply()
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
        baseTx.printTransactionDetails();
    }

    public static void main(String[] args) {
        // This is the client code
        // Uncomment the following lines to test the class which you would like to test

        // testTransaction1()
        // testTransaction2()
        // testTransaction3()
        // testTransaction4()
        testLecture4Transactions();
    }
}