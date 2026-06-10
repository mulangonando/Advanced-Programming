import java.util.Calendar;

public class DepositTrasaction extends BaseTransaction 
    public DepositTrasaction(int amount, @NotNull Calendar date)
public class DepositTransaction extends BaseTransaction 
    public DepositTransaction(int amount, @NotNull Calendar date){
        super(amount, date);
    }
    private boolean checkDepositAmount(int amt){
    }

    // Method to print a transaction receipt or details
    public void printTransactionDetails()
        System.out.println("Deposit Trasaction: "+this.toString());
    @Override
    public void printTransactionDetails() {
        System.out.println("Deposit Transaction: "+this.toString());
    }

    public void apply(BankAccount ba)
    @Override
    public void apply(BankAccount ba) throws InsufficientFundsException 
        double curr_balance = ba.getBalance();
        double new_balance = curr_balance + getAmount();
        ba.setBalance(new_balance);