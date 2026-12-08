package org.howard.edu.lsp.finalexam.question1;
 
/**
 * Defines the contract for a payment processing strategy.
 */

public interface PaymentStrategy {
    /**
     * Processes a payment of the specified amount.
     *
     * @param amount The amount to be processed.
     * @return a message describing the payment processing result.
     */
    String processPayment(double amount);
}