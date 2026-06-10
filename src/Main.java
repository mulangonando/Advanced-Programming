import Lecture1_adt.*; // Import all classes from Lecture1_adt package to be used in this client code

import Lecture4_interfaces_abstract_classes.*; // Import all classes for Assignment 1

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


    // ========================================================================================
    // ASSIGNMENT 1 - CLIENT TEST CODE (Question 4)
    // Testing the functionality of DepositTransaction and WithdrawalTransaction
    // ========================================================================================

    /**
     * Test the DepositTransaction class.
     * Creates a BankAccount, applies a deposit, and prints details.
     */
    public static void testDepositTransaction() {
        System.out.println("\n============================================");
        System.out.println("  TEST: DepositTransaction ");
        System.out.println("============================================\n");

        // Create a BankAccount with an initial balance of 1000
        BankAccount account = new BankAccount(1000);
        System.out.println("Initial Account Balance: " + account.getBalance());

        // Create a DepositTransaction of 500
        Calendar date = new GregorianCalendar(2024, Calendar.OCTOBER, 15);
        DepositTrasaction deposit = new DepositTrasaction(500, date);

        // Print deposit transaction details
        deposit.printTransactionDetails();

        // Apply the deposit to the bank account
        deposit.apply(account);
        System.out.println("Balance After Deposit: " + account.getBalance());

        System.out.println("\n--- Testing Polymorphism (Type Casting to BaseTransaction) ---");
        // Type cast the DepositTransaction to BaseTransaction (early binding vs late binding)
        BaseTransaction baseRef = deposit; // Upcasting: subtype -> base type
        System.out.println("Calling apply() through BaseTransaction reference:");
        // Late binding: even though baseRef is of type BaseTransaction,
        // the overridden apply() in DepositTrasaction will be called at runtime
        try {
            baseRef.apply(account);
        } catch (InsufficientFundsException e) {
            System.out.println("Exception: " + e.getMessage());
        }
        System.out.println("Balance After Second Deposit (via BaseTransaction ref): " + account.getBalance());

        // Print details using the base reference (late binding for printTransactionDetails too)
        baseRef.printTransactionDetails();
    }

    /**
     * Test the WithdrawalTransaction class including:
     * - Successful withdrawal
     * - Withdrawal reversal
     * - Withdrawal with insufficient funds (throws exception)
     * - Overloaded apply with partial withdrawal (try-catch-finally)
     */
    public static void testWithdrawalTransaction() {
        System.out.println("\n============================================");
        System.out.println("  TEST: WithdrawalTransaction ");
        System.out.println("============================================\n");

        // Create a BankAccount with an initial balance of 1000
        BankAccount account = new BankAccount(1000);
        System.out.println("Initial Account Balance: " + account.getBalance());

        // --- Test 1: Successful Withdrawal ---
        System.out.println("\n--- Test 1: Successful Withdrawal ---");
        Calendar date1 = new GregorianCalendar(2024, Calendar.OCTOBER, 20);
        WithdrawalTransaction withdrawal1 = new WithdrawalTransaction(300, date1);
        withdrawal1.printTransactionDetails();

        try {
            withdrawal1.apply(account);
        } catch (InsufficientFundsException e) {
            System.out.println("Exception: " + e.getMessage());
        }
        System.out.println("Balance After Withdrawal: " + account.getBalance());

        // --- Test 2: Reversal of Withdrawal ---
        System.out.println("\n--- Test 2: Reversing the Withdrawal ---");
        boolean reversed = withdrawal1.reverse();
        System.out.println("Reversal Successful: " + reversed);
        System.out.println("Balance After Reversal: " + account.getBalance());

        // --- Test 3: Withdrawal with Insufficient Funds (using throws) ---
        System.out.println("\n--- Test 3: Withdrawal with Insufficient Funds (throws) ---");
        Calendar date2 = new GregorianCalendar(2024, Calendar.NOVEMBER, 5);
        WithdrawalTransaction withdrawal2 = new WithdrawalTransaction(5000, date2);

        try {
            withdrawal2.apply(account); // This should throw InsufficientFundsException
        } catch (InsufficientFundsException e) {
            System.out.println("Exception Caught: " + e.getMessage());
            System.out.println("Shortfall Amount: " + e.getShortfall());
        }
        System.out.println("Balance After Failed Withdrawal: " + account.getBalance());

        // --- Test 4: Overloaded apply() - Partial Withdrawal with try-catch-finally ---
        System.out.println("\n--- Test 4: Partial Withdrawal (Overloaded apply with try-catch-finally) ---");
        BankAccount account2 = new BankAccount(200);
        System.out.println("Account2 Initial Balance: " + account2.getBalance());

        Calendar date3 = new GregorianCalendar(2024, Calendar.NOVEMBER, 10);
        WithdrawalTransaction withdrawal3 = new WithdrawalTransaction(500, date3);

        // Use the overloaded apply() method which handles partial withdrawals
        withdrawal3.apply(account2, true);
        System.out.println("Account2 Balance After Partial Withdrawal: " + account2.getBalance());
        System.out.println("Amount Not Withdrawn: " + withdrawal3.getAmountNotWithdrawn());

        // --- Test 5: Overloaded apply() on Zero Balance Account ---
        System.out.println("\n--- Test 5: Withdrawal on Zero Balance Account ---");
        BankAccount account3 = new BankAccount(0);
        System.out.println("Account3 Initial Balance: " + account3.getBalance());

        Calendar date4 = new GregorianCalendar(2024, Calendar.DECEMBER, 1);
        WithdrawalTransaction withdrawal4 = new WithdrawalTransaction(100, date4);
        withdrawal4.apply(account3, true);
        System.out.println("Account3 Balance: " + account3.getBalance());

        // --- Test 6: Polymorphism - Type casting WithdrawalTransaction to BaseTransaction ---
        System.out.println("\n--- Test 6: Polymorphism (Type Casting to BaseTransaction) ---");
        BankAccount account4 = new BankAccount(2000);
        System.out.println("Account4 Initial Balance: " + account4.getBalance());

        Calendar date5 = new GregorianCalendar(2024, Calendar.DECEMBER, 15);
        WithdrawalTransaction withdrawal5 = new WithdrawalTransaction(400, date5);

        // Upcast to BaseTransaction
        BaseTransaction baseRef = withdrawal5;
        System.out.println("Calling apply() through BaseTransaction reference:");
        // Late binding: the overridden apply() in WithdrawalTransaction will be called
        try {
            baseRef.apply(account4);
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
        System.out.println("Account4 Balance After Withdrawal (via BaseTransaction ref): " + account4.getBalance());

        // Print details using the base reference
        baseRef.printTransactionDetails();
    }

    /**
     * Test BaseTransaction directly to show the difference in apply() behavior
     * compared to the subclasses.
     */
    public static void testBaseTransaction() {
        System.out.println("\n============================================");
        System.out.println("  TEST: BaseTransaction (Superclass) ");
        System.out.println("============================================\n");

        BankAccount account = new BankAccount(1500);
        System.out.println("Initial Account Balance: " + account.getBalance());

        Calendar date = new GregorianCalendar(2024, Calendar.OCTOBER, 10);
        BaseTransaction baseTxn = new BaseTransaction(750, date);

        // Apply the base transaction - should NOT modify the balance
        try {
            baseTxn.apply(account);
        } catch (InsufficientFundsException e) {
            System.out.println("Exception: " + e.getMessage());
        }
        System.out.println("Balance After BaseTransaction apply(): " + account.getBalance());
        System.out.println("(Note: BaseTransaction.apply() does NOT modify the balance)\n");
    }


    public static void main(String[] args) {
        // This is the client code
        // Uncomment the following lines to test the class which you would like to test

        // testTransaction1()
        // testTransaction2()
        // testTransaction3()
        // testTransaction4()

        // ===== Assignment 1 Test Code =====
        // Test the BaseTransaction superclass behavior
        testBaseTransaction();

        // Test the DepositTransaction subclass (Q1 & Q4)
        testDepositTransaction();

        // Test the WithdrawalTransaction subclass (Q1, Q2, Q3 & Q4)
        testWithdrawalTransaction();
    }
}