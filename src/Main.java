public class Main {
    public static void main(String[] args) {
        System.out.println("========== STARTING TRANSACTION SYSTEM TESTS ==========");

        BankAccount account = new BankAccount(500.0);
        System.out.println("Initial Balance: $" + account.getBalance());

        System.out.println("\n--- 1. Testing Standard Deposit ---");
        DepositTransaction deposit = new DepositTransaction(200.0, "TXN-DEP-001");
        deposit.printTransactionDetails();
        try {
            deposit.apply(account);
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n--- 2. Testing Standard Withdrawal ---");
        WithdrawalTransaction withdrawal1 = new WithdrawalTransaction(100.0, "TXN-WIT-001");
        withdrawal1.printTransactionDetails();
        try {
            withdrawal1.apply(account);
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n--- 3. Testing Transaction Reversal ---");
        withdrawal1.reverse();

        System.out.println("\n--- 4. Testing Insufficient Funds Exception ---");
        WithdrawalTransaction withdrawal2 = new WithdrawalTransaction(1000.0, "TXN-WIT-002");
        try {
            withdrawal2.apply(account);
        } catch (InsufficientFundsException e) {
            System.out.println("EXPECTED EXCEPTION CAUGHT: " + e.getMessage());
        }

        System.out.println("\n--- 5. Testing Partial Withdrawal ---");
        WithdrawalTransaction withdrawal3 = new WithdrawalTransaction(800.0, "TXN-WIT-003");
        withdrawal3.apply(account, true); 

        System.out.println("\n--- 6. Testing Polymorphism & Type Casting ---");
        BaseTransaction polyTransaction = new DepositTransaction(50.0, "TXN-POLY-001");
        polyTransaction.printTransactionDetails();
        
        try {
            polyTransaction.apply(account); 
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n========== TESTS COMPLETED ==========");
    }
}