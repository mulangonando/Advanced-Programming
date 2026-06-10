package Lecture4_interfaces_abstract_classes;

import org.jetbrains.annotations.NotNull;

import java.util.Calendar;

/**
 * DepositTransaction - A subclass of BaseTransaction that handles deposit operations.
 * Deposits are irreversible (no reverse() method provided).
 * Overrides the apply() method to add the transaction amount to the bank account balance.
 */
public class DepositTrasaction extends BaseTransaction {

    /**
     * DepositTransaction Constructor
     * @param amount the deposit amount as an integer
     * @param date Not null, the date of the transaction
     */
    public DepositTrasaction(int amount, @NotNull Calendar date){
        super(amount, date);
    }

    /**
     * Validates the deposit amount.
     * @param amt the amount to check
     * @return true if the amount is non-negative, false otherwise
     */
    private boolean checkDepositAmount(int amt){
        if (amt < 0){
           return false;
        }
        else{
            return  true;
        }
    }

    /**
     * printTransactionDetails() - Overrides BaseTransaction to print deposit-specific details.
     * Displays the type of transaction (Deposit) along with the transaction information.
     */
    @Override
    public void printTransactionDetails(){
        System.out.println("-------- Deposit Transaction Details --------");
        System.out.println("Transaction ID: \t" + getTransactionID());
        System.out.println("Deposit Amount: \t" + getAmount());
        System.out.println("Transaction Date: \t" + getDate().getTime());
        System.out.println("----------------------------------------------");
    }

    /**
     * apply() - Overrides BaseTransaction's apply() method.
     * Adds the deposit amount to the bank account's current balance.
     * This demonstrates method overriding and polymorphism (late binding):
     * even if a DepositTransaction is referenced by a BaseTransaction variable,
     * this overridden method will be called at runtime.
     * @param ba the BankAccount to apply the deposit to
     */
    @Override
    public void apply(BankAccount ba){
        double curr_balance = ba.getBalance();
        double new_balance = curr_balance + getAmount();
        ba.setBalance(new_balance);
        System.out.println("Deposit Applied Successfully. New Balance: " + ba.getBalance());
    }
}
