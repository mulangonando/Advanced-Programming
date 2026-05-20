package Lecture4_interfaces_abstract_classes;

public class InsufficientFundsException
        extends Exception {
    // Constructor that accepts a message to describe the exception
    public InsufficientFundsException(String message) {
        super(message);// Call the constructor of the superclass (Exception) with the provided message
    }
}
