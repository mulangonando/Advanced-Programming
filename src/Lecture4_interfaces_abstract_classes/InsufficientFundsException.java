package Lecture4_interfaces_abstract_classes;

/**
 * InsufficientFundsException - Custom exception class for handling insufficient funds
 * during withdrawal transactions.
 * Extends Exception to make it a checked exception (actual Java Exception class via inheritance).
 * This demonstrates using inheritance to create a custom Java Exception class.
 */
public class InsufficientFundsException extends Exception {

    private final double shortfall; // The amount that could not be withdrawn

    /**
     * Constructor with a custom error message.
     * @param message the error message describing the exception
     */
    public InsufficientFundsException(String message) {
        super(message);
        this.shortfall = 0;
    }

    /**
     * Constructor with a custom error message and the shortfall amount.
     * @param message the error message describing the exception
     * @param shortfall the amount that could not be covered by the account balance
     */
    public InsufficientFundsException(String message, double shortfall) {
        super(message);
        this.shortfall = shortfall;
    }

    /**
     * Gets the shortfall amount (the amount not withdrawn due to insufficient funds).
     * @return the shortfall amount as a double
     */
    public double getShortfall() {
        return shortfall;
    }
}
