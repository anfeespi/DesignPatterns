package dev.anfeespi.designpatterns.adapter;

import org.springframework.stereotype.Component;

/**
 * ADAPTER CLASS - Makes the third-party system work with our interface
 * This is the key component that bridges the incompatible interfaces
 */
@Component
public class PaymentAdapter implements PaymentProcessor {

    // The third-party system we're adapting
    private ThirdParty thirdPartyGateway;
    private String currentTransactionId;

    public PaymentAdapter() {
        this.thirdPartyGateway = new ThirdParty();
        System.out.println("PaymentAdapter initialized with ThirdParty");
    }

    /**
     * ADAPTER METHOD - Converts our interface to third-party interface
     * This method adapts the call from our expected interface to the third-party format
     */
    @Override
    public boolean processPayment(double amount, String customerInfo) {
        System.out.println("PaymentAdapter: Converting payment request...");
        System.out.println("Input - Amount: $" + amount + ", Customer Info: " + customerInfo);

        try {
            // ADAPTATION LOGIC:
            // 1. Parse our customerInfo format to extract what third-party needs
            String[] infoParts = customerInfo.split(",");
            String customerName = infoParts.length > 0 ? infoParts[0].trim() : "Unknown Customer";

            // 2. Provide default card number (in real app, this would come from somewhere else)
            String cardNumber = "**** **** **** 1234";

            // 3. Call third-party method with adapted parameters
            System.out.println("dapting call to third-party format:");
            currentTransactionId = thirdPartyGateway.makePayment(cardNumber, customerName, amount);

            // 4. Use third-party verification method
            boolean isSuccess = thirdPartyGateway.verifyPayment(currentTransactionId);

            System.out.println("Payment adaptation " + (isSuccess ? "successful" : "failed"));
            return isSuccess;

        } catch (Exception e) {
            System.out.println("Payment processing failed: " + e.getMessage());
            return false;
        }
    }

    /**
     * ADAPTER METHOD - Converts third-party response to our expected format
     */
    @Override
    public String getTransactionId() {
        // Adapt the third-party method name to our interface
        return thirdPartyGateway.getLastTransactionReference();
    }
}