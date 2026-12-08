package org.howard.edu.lsp.finalexam.question1;

/**
 * Payment strategy for PayPal payments
 */
public class PayPalPaymentStrategy implements PaymentStrategy {

    /**
    * Process a PayPal payment.
    * 
    * @param amount the amount to be paid
    * @return a message describing the payment processing result
    */
    @Override
    public String processPayment(double amount) {
        return "Processing PayPal payment: $" + amount;
    }
}