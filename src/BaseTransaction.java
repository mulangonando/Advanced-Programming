import java.util.Calendar;

public class BaseTransaction implements TransactionInterface {
    protected double amount;
    protected Calendar date;
    protected String transactionID;

    public BaseTransaction(double amount, String transactionID) {
        this.amount = amount;
        this.date = Calendar.getInstance();
        this.transactionID = transactionID;
    }

    @Override
    public double getAmount() {
        return amount;
    }

    @Override
    public Calendar getDate() {
        return date;
    }

    @Override
    public String getTransactionID() {
        return transactionID;
    }

    public void printTransactionDetails() {
        System.out.println("Transaction ID: " + transactionID);
        System.out.println("Date: " + date.getTime());
        System.out.println("Amount: $" + amount);
    }

    public void apply(BankAccount ba) throws InsufficientFundsException {
        System.out.println("Base transaction applied. No changes made to balance.");
    }
}