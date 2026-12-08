package org.howard.edu.lsp.finalexam.question1;

/**
 * Context class for the Strategy pattern. Holds a reference to a
 * {@link PaymentStrategy} and delegates payment processing to it.
 * The strategy can be changed at runtime via {@link #setPaymentType(String)}.
 */
public class PaymentProcessor {

    private PaymentStrategy strategy;

    /**
     * Constructs a PaymentProcessor with no payment type selected.
     */
    public PaymentProcessor() {
        // no strategy selected yet
    }
 
    /**
     * Selects the payment strategy to use, based on a case-insensitive
     * payment type name.
     *
     * @param paymentType one of "CREDIT", "PAYPAL", or "BANK" (case-insensitive)
     * @throws IllegalArgumentException if the payment type is unsupported
     */
    public void setPaymentType(String paymentType) {
        if (paymentType == null) {
            throw new IllegalArgumentException("Unsupported payment type");
        }
        if (paymentType.equalsIgnoreCase("CREDIT")) {
            this.strategy = new CreditCardPaymentStrategy();
        } else if (paymentType.equalsIgnoreCase("PAYPAL")) {
            this.strategy = new PayPalPaymentStrategy();
        } else if (paymentType.equalsIgnoreCase("BANK")) {
            this.strategy = new BankTransferPaymentStrategy();
        } else {
            throw new IllegalArgumentException("Unsupported payment type");
        }
    }

    /**
     * Processes a payment using the currently selected strategy.
     *
     * @param amount the payment amount
     * @return the payment message produced by the selected strategy
     * @throws IllegalStateException if no payment type has been selected
     */
    public String processPayment(double amount) {
        if (strategy == null) {
            throw new IllegalStateException("No payment type selected");
        }
        return strategy.processPayment(amount);
    }
}