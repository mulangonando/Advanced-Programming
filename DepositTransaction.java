public class DepositTransaction extends BaseTransaction {

    public DepositTransaction(double amount,
                              String transactionID) {
        super(amount, transactionID);
    }

    @Override
    public void apply(BankAccount ba) {
        ba.deposit(amount);
        System.out.println(
                "Deposit of " + amount +
                " completed.");
    }
}