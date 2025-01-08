package Lecture4_interfaces_abstract_classes;

import org.jetbrains.annotations.NotNull;

import java.util.Calendar;

public abstract class BaseTransaction implements TransactionInterface {
    private final int amount;
    private final Calendar date;
    private final String transactionID;

    /**
     * Lecture1_adt.TransactionInterface Constructor
     * @param amount in an integer
     * @param date: Not null, and must be a Calendar object
     * @return void
     * Instialises the field, attributes of a transaction
     * Creates a object of this
     */
    public BaseTransaction(int amount, @NotNull Calendar date)  {
        this.amount = amount;
        this.date = (Calendar) date.clone();
        int uniq = (int) Math.random()*10000;
        transactionID = date.toString()+uniq;
    }

    /**
     * getAmount()
     * @return integer
     */

     @Override
    public double getAmount() {
        return amount; // Because we are dealing with Value types we need not worry about what we return
    }

    /**
     * getDate()
     * @return Calendar Object
     */

     @Override
    public Calendar getDate() {
//        return date;    // Because we are dealing with Reference types we need to judiciously copy what our getters return
        return (Calendar) date.clone(); // Defensive copying or Judicious Copying
    }

    // Method to get a unique identifier for the transaction
    @Override
    public String getTransactionID(){
        return  transactionID;
    }
    // Method to print a transaction receipt or details
    @Override
    public abstract void printTransactionDetails(){
        System.out.println("Transaction ID: " + transactionID);
        System.out.println("Date: " + date.getTime());
        System.out.println("Amount: " + amount);
    }
    @Override
    public abstract void apply(BankAccount ba){
        // Default implementation: Just prints a message
        System.out.println("Applying base transaction...");
    }
    @Override
    public boolean reverse(BankAccount ba) {
        System.out.println("Reverse not supported for base transaction.");
        return false;
    }
    @Override
    public void apply(BankAccount ba) throws InsufficientFundsException {
        // Default implementation: Just prints a message
        System.out.println("Applying base transaction...");
    }
}
