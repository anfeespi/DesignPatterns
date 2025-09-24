package dev.anfeespi.designpatterns.adapter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * CLIENT CLASS - Uses the adapter
 * This shows how our pizzeria code uses the payment processor
 * without knowing about the third-party implementation details
 */
@Service
public class PizzaPaymentService {

    @Autowired
    private PaymentProcessor paymentProcessor;  //Adapter

    /**
     * Process pizza order payment
     * This method doesn't know or care about the third-party system
     */
    public boolean processPizzaPayment(String customerName, String email, double pizzaCost) {
        System.out.println("PizzaPaymentService: Processing pizza payment");
        System.out.println("Customer: " + customerName);
        System.out.println("Cost: $" + pizzaCost);

        // Format customer info in our expected format
        String customerInfo = customerName + "," + email;

        // Use our standard interface (doesn't know about third-party details)
        boolean success = paymentProcessor.processPayment(pizzaCost, customerInfo);

        if (success) {
            String transactionId = paymentProcessor.getTransactionId();
            System.out.println("Pizza payment successful! Transaction: " + transactionId);
        } else {
            System.out.println("Pizza payment failed!");
        }

        return success;
    }
}