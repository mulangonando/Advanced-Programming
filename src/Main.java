import Lecture1_adt.*; // Import all classes from Lecture1_adt package
import Lecture4_interfaces_abstract_classes.*; // Import Lecture4 classes

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void testTransaction1() {
        Calendar d1 = new GregorianCalendar(); 
        Lecture1_adt.Transaction1 t1 = new Lecture1_adt.Transaction1(1000, d1); 

        System.out.println(t1.toString());
        System.out.println("Lecture1_adt.TransactionInterface Amount: \t " + t1.amount);
        System.out.println("Lecture1_adt.TransactionInterface Date: \t " + t1.date);
    }

    public static Transaction2 makeNextPayment(Transaction2 t) {
        Calendar d =  t.getDate();
        d.add(Calendar.MONTH, 1);
        return new Transaction2(t.getAmount(), d);
    }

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
    }

    public static List<Transaction3> makeYearOfPayments (int amount) throws NullPointerException {
        List<Transaction3> listOfTransaction3s = new ArrayList<Transaction3>();
        Calendar date = new GregorianCalendar(2024, Calendar.JANUARY, 3);

        for (int i = 0; i < 12; i++) {
            listOfTransaction3s.add(new Transaction3(amount, date));
            date.add(Calendar.MONTH, 1);
        }
        return listOfTransaction3s;
    }

    public static void testTransaction3() {
        List<Transaction3> allPaymentsIn2024 = makeYearOfPayments(1000);

        for (Transaction3 t3 : allPaymentsIn2024) {
            for (Transaction3 transact : allPaymentsIn2024) {
                System.out.println("\n\n  ::::::::::::::::::::::::::::::::::::::::::::\n");
                System.out.println("Lecture1_adt.TransactionInterface Amount: \t "+transact.getAmount());
                System.out.println("Lecture1_adt.TransactionInterface Date: \t "+transact.getDate().getTime());
            }
        }
    }

    public static List<Transaction4> makeYearOfPaymentsFinal (int amount) throws NullPointerException {
        List<Transaction4> listOfTransaction4s = new ArrayList<Transaction4>();
        Calendar date = new GregorianCalendar(2024, Calendar.JANUARY, 3);

        for (int i = 0; i < 12; i++) {
            listOfTransaction4s.add(new Transaction4(amount, date));
            date.add(Calendar.MONTH, 1);
        }
        return listOfTransaction4s;
    }

    public static void testTransaction4() {
        List<Transaction4> transactionsIn2024 = makeYearOfPaymentsFinal(1200);

        for (Transaction4 transact : transactionsIn2024) {
            System.out.println("\n\n  ::::::::::::::::::::::::::::::::::::::::::::\n");
            System.out.println("Lecture1_adt.TransactionInterface Amount: \t "+transact.getAmount());
            System.out.println("Lecture1_adt.TransactionInterface Date: \t "+transact.getDate().getTime());
        }
    }

    /**
     * Test function for Advanced Programming Assignment 1 (Lecture 4 classes).
     */
    public static void testLecture4Transactions() {
        System.out.println("\n=== STARTING TEST FOR LECTURE 4 TRANSACTIONS (ASSIGNMENT 1) ===\n");

        // Create a BankAccount with initial balance of $100
        BankAccount account = new BankAccount(100.0);
        System.out.println("Initial Bank Account Balance: $" + account.getBalance());

        Calendar now = new GregorianCalendar();

        // 1. Test BaseTransaction concrete class behavior
        System.out.println("\n--- Testing Concrete BaseTransaction ---");
        BaseTransaction baseTx = new BaseTransaction(50, now);
        baseTx.printTransactionDetails();
        try {
            baseTx.apply(account); // Applies base transaction (no balance change)
        } catch (InsufficientFundsException e) {
            System.out.println("Exception: " + e.getMessage());
        }
        System.out.println("Balance after BaseTransaction: $" + account.getBalance());

        // 2. Test DepositTransaction
        System.out.println("\n--- Testing DepositTransaction ---");
        DepositTrasaction depositTx = new DepositTrasaction(150, now);
        depositTx.printTransactionDetails();
        try {
            depositTx.apply(account);
            System.out.println("Successfully deposited $150. New balance: $" + account.getBalance());
        } catch (InsufficientFundsException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        // 3. Test WithdrawalTransaction (Successful)
        System.out.println("\n--- Testing WithdrawalTransaction (Successful) ---");
        WithdrawalTransaction withdrawalTx1 = new WithdrawalTransaction(80, now);
        withdrawalTx1.printTransactionDetails();
        try {
            withdrawalTx1.apply(account);
            System.out.println("Successfully withdrew $80. New balance: $" + account.getBalance());
        } catch (InsufficientFundsException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        // 4. Test WithdrawalTransaction (Reversal)
        System.out.println("\n--- Testing Reversal of WithdrawalTransaction ---");
        withdrawalTx1.reverse();
        System.out.println("Balance after Reversal: $" + account.getBalance());

        // 5. Test WithdrawalTransaction (Insufficient Funds Exception)
        System.out.println("\n--- Testing WithdrawalTransaction (Insufficient Funds) ---");
        WithdrawalTransaction withdrawalTx2 = new WithdrawalTransaction(500, now);
        try {
            withdrawalTx2.apply(account);
        } catch (InsufficientFundsException e) {
            System.out.println("Caught Expected Exception: " + e.getMessage());
        }
        System.out.println("Balance after failed withdrawal: $" + account.getBalance());

        // 6. Test WithdrawalTransaction Overloaded Partial Withdrawal
        System.out.println("\n--- Testing Overloaded apply() (Partial Withdrawal) ---");
        // Remaining balance is $250. Request $400 withdrawal with allowPartial = true
        WithdrawalTransaction partialTx = new WithdrawalTransaction(400, now);
        partialTx.apply(account, true);
        System.out.println("Status after partial withdrawal attempt:");
        partialTx.printTransactionDetails();

        // 7. Test Type Casting (Polymorphism)
        System.out.println("\n--- Testing Polymorphism via Type Casting ---");
        BankAccount account2 = new BankAccount(300.0);
        System.out.println("Created Account 2 with balance: $" + account2.getBalance());

        // Casting subtypes to base class type
        BaseTransaction polyDeposit = (BaseTransaction) new DepositTrasaction(100, now);
        BaseTransaction polyWithdrawal = (BaseTransaction) new WithdrawalTransaction(50, now);

        System.out.println("\nApplying casted DepositTransaction via base reference:");
        try {
            polyDeposit.apply(account2);
            System.out.println("Account 2 Balance: $" + account2.getBalance());
        } catch (InsufficientFundsException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        System.out.println("\nApplying casted WithdrawalTransaction via base reference:");
        try {
            polyWithdrawal.apply(account2);
            System.out.println("Account 2 Balance: $" + account2.getBalance());
        } catch (InsufficientFundsException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        System.out.println("\n=== LECTURE 4 TRANSACTIONS TEST COMPLETED ===\n");
    }

    public static void main(String[] args) {
        // Run the Assignment 1 tests
        testLecture4Transactions();
    }
}