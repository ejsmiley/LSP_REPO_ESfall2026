package org.howard.edu.lsp.exam.question1;

/**
 * Payment strategy for Bank Transfer payments.
 */
public class BankTransferPaymentStrategy implements PaymentStrategy {

    /**
     * Process a bank transfer payment.
     * 
     * @param amount the amount to be paid
     * @return a message describing the payment processing result
     */
    @Override
    public String processPayment(double amount) {
        return "Processing bank transfer payment: $" + amount;
    }
}