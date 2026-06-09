package Lecture4_interfaces_abstract_classes;

/**
 * Custom Exception class representing insufficient funds for withdrawal transactions.
 * Inherits from the standard Java Exception class.
 */
public class InsufficientFundsException extends Exception {
    
    /**
     * Constructor for InsufficientFundsException.
     * @param message The detailed error message.
     */
    public InsufficientFundsException(String message) {
        super(message);
    }
}
