package Lecture4_interfaces_abstract_classes;

/**
 * Custom Exception class representing insufficient funds in a BankAccount
 * during a withdrawal transaction.
 */
public class InsufficientFundsException extends Exception {
    
    public InsufficientFundsException() {
        super("Insufficient funds in the account.");
    }

    public InsufficientFundsException(String message) {
        super(message);
    }
}
