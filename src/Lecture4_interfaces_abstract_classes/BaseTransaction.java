     * getAmount()
     * @return integer
     

    public double getAmount() {
        return amount; // Because we are dealing with Value types we need not worry about what we return
    }
     * getDate()
     * @return Calendar Object


    public Calendar getDate() {
//        return date;    // Because we are dealing with Reference types we need to judiciously copy what our getters return
        return (Calendar) date.clone(); // Defensive copying or Judicious Copying
    }

    // Method to get a unique identifier for the transaction

    public String getTransactionID(){
        return  transactionID;
    }
    // Method to print a transaction receipt or details
    public abstract void printTransactionDetails();
    public abstract void apply(BankAccount ba);

    public  void printTransactionDetails() {
        System.out.println("Transaction ID: " + transactionID + "|Amount: $" + amount);
    }
    public  void apply(BankAccount ba) throws InsufficientFundsException
            //using this since it is a base implementation it does not know whether it is adding or removing money.
    {
        System.out.println("Applying a standard base transaction record");
    }
