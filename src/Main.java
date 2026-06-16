import java.util.Calendar;

public class Main {

    // ------------------------------------------------------------------ //
    //  Helper: separator line                                              //
    // ------------------------------------------------------------------ //
    private static void section(String title) {
        System.out.println("\n" + "=".repeat(55));
        System.out.println("  " + title);
        System.out.println("=".repeat(55));
    }

  
    //  Test 1 — BaseTransaction (base / early-binding apply)              //
  
    static void testBaseTransaction() {
        section("TEST 1 — BaseTransaction.apply() [early binding]");

        BankAccount account = new BankAccount("ACC-001", 1000.00);
        Calendar today = Calendar.getInstance();

        // BaseTransaction is a concrete class — instantiate directly
        BaseTransaction base = new BaseTransaction(250.00, today);
        base.printTransactionDetails();

        System.out.println("\nAccount before apply: " + account);
        try {
            base.apply(account);   // calls BaseTransaction.apply() — no balance change
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("Account after apply : " + account);
    }

    // ------------------------------------------------------------------ //
    //  Test 2 — DepositTransaction                                         //
    // ------------------------------------------------------------------ //
    static void testDepositTransaction() {
        section("TEST 2 — DepositTransaction.apply()");

        BankAccount account = new BankAccount("ACC-002", 500.00);
        Calendar today = Calendar.getInstance();

        DepositTransaction deposit = new DepositTransaction(300.00, today);

        System.out.println("Account before deposit: " + account);
        try {
            deposit.apply(account);
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("Account after deposit : " + account);
    }

    // ------------------------------------------------------------------ //
    //  Test 3 — WithdrawalTransaction: sufficient funds                   //
    // ------------------------------------------------------------------ //
    static void testWithdrawalSufficientFunds() {
        section("TEST 3 — WithdrawalTransaction.apply() [sufficient funds]");

        BankAccount account = new BankAccount("ACC-003", 800.00);
        Calendar today = Calendar.getInstance();

        WithdrawalTransaction withdrawal = new WithdrawalTransaction(200.00, today);

        System.out.println("Account before withdrawal: " + account);
        try {
            withdrawal.apply(account);
        } catch (InsufficientFundsException e) {
            System.out.println("UNEXPECTED ERROR: " + e.getMessage());
        }
        System.out.println("Account after withdrawal : " + account);
    }

    // ------------------------------------------------------------------ //
    //  Test 4 — WithdrawalTransaction: insufficient funds (throws)        //
    // ------------------------------------------------------------------ //
    static void testWithdrawalInsufficientFunds() {
        section("TEST 4 — WithdrawalTransaction.apply() [insufficient funds]");

        BankAccount account = new BankAccount("ACC-004", 50.00);
        Calendar today = Calendar.getInstance();

        WithdrawalTransaction withdrawal = new WithdrawalTransaction(200.00, today);

        System.out.println("Account before withdrawal: " + account);
        try {
            withdrawal.apply(account);
        } catch (InsufficientFundsException e) {
            System.out.println("Caught InsufficientFundsException: " + e.getMessage());
            System.out.printf("  Shortfall: %.2f%n", e.getShortfall());
        }
        System.out.println("Account after (unchanged): " + account);
    }

    // ------------------------------------------------------------------ //
    //  Test 5 — Type casting: subtype → base type (late-binding demo)     //
    // ------------------------------------------------------------------ //
    static void testPolymorphismTypeCast() {
        section("TEST 5 — Polymorphism / late binding via type cast");

        BankAccount account = new BankAccount("ACC-005", 1000.00);
        Calendar today = Calendar.getInstance();

        // Create subtype objects
        DepositTransaction depositSub    = new DepositTransaction(400.00, today);
        WithdrawalTransaction withdrawSub = new WithdrawalTransaction(150.00, today);

        // Cast subtypes to base type — the reference is BaseTransaction,
        // but the actual object is still Deposit / Withdrawal.
        BaseTransaction baseRef1 = (BaseTransaction) depositSub;
        BaseTransaction baseRef2 = (BaseTransaction) withdrawSub;

        System.out.println("Calling apply() via BaseTransaction reference on DepositTransaction:");
        System.out.println("Account before: " + account);
        // LATE BINDING: JVM resolves to DepositTransaction.apply() at runtime
        try {
            baseRef1.apply(account);
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("Account after deposit (via base ref): " + account);

        System.out.println("\nCalling apply() via BaseTransaction reference on WithdrawalTransaction:");
        try {
            // LATE BINDING: JVM resolves to WithdrawalTransaction.apply() at runtime
            baseRef2.apply(account);
        } catch (InsufficientFundsException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        System.out.println("Account after withdrawal (via base ref): " + account);
    }

    // ------------------------------------------------------------------ //
    //  Test 6 — Partial withdrawal (overloaded apply + try-catch-finally) //
    // ------------------------------------------------------------------ //
    static void testPartialWithdrawal() {
        section("TEST 6 — Partial withdrawal [overloaded apply(ba, true)]");

        BankAccount account = new BankAccount("ACC-006", 80.00);
        Calendar today = Calendar.getInstance();

        // Try to withdraw 200 when only 80 is available
        WithdrawalTransaction withdrawal = new WithdrawalTransaction(200.00, today);

        System.out.println("Account before: " + account);
        try {
            withdrawal.apply(account, true);  // allowPartial = true
        } catch (InsufficientFundsException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        System.out.printf("Amount not withdrawn: %.2f%n", withdrawal.getAmountNotWithdrawn());
        System.out.println("Account after: " + account);
    }

    // ------------------------------------------------------------------ //
    //  Test 7 — reverse() a withdrawal                                    //
    // ------------------------------------------------------------------ //
    static void testReverseWithdrawal() {
        section("TEST 7 — Reversing a WithdrawalTransaction");

        BankAccount account = new BankAccount("ACC-007", 500.00);
        Calendar today = Calendar.getInstance();

        WithdrawalTransaction withdrawal = new WithdrawalTransaction(150.00, today);

        System.out.println("Account before withdrawal : " + account);
        try {
            withdrawal.apply(account);
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("Account after withdrawal  : " + account);

        // Now reverse it
        boolean reversed = withdrawal.reverse();
        System.out.println("Reversal successful: " + reversed);
        System.out.println("Account after reversal    : " + account);

        // Attempt a second reversal (should fail)
        System.out.println("\nAttempting second reversal...");
        withdrawal.reverse();
    }

    // ------------------------------------------------------------------ //
    //  Test 8 — Zero-balance account (partial withdrawal edge case)       //
    // ------------------------------------------------------------------ //
    static void testZeroBalance() {
        section("TEST 8 — Zero balance account [should throw]");

        BankAccount account = new BankAccount("ACC-008", 0.00);
        Calendar today = Calendar.getInstance();

        WithdrawalTransaction withdrawal = new WithdrawalTransaction(100.00, today);

        try {
            withdrawal.apply(account, true);  // allowPartial, but balance is 0
        } catch (InsufficientFundsException e) {
            System.out.println("Correctly caught: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        testBaseTransaction();
        testDepositTransaction();
        testWithdrawalSufficientFunds();
        testWithdrawalInsufficientFunds();
        testPolymorphismTypeCast();
        testPartialWithdrawal();
        testReverseWithdrawal();
        testZeroBalance();

        System.out.println("\n" + "=".repeat(55));
        System.out.println("  All tests complete.");
        System.out.println("=".repeat(55));
    }
}
