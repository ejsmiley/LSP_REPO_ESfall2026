package org.howard.edu.lsp.finalexam.question1;

/**
 * Payment strategy for Credit Cards
 */
public class CreditCardPaymentStrategy implements PaymentStrategy {

    /**
     * Process a credit card payment.
     * 
     * @param amount the amount to be paid
     * @return a message describing the payment processing result
     */
    @Override
    public String processPayment(double amount) {
        return "Processing credit card payment: $" + amount;
    }
}