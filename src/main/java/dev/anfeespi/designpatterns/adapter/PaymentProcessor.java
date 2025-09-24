package dev.anfeespi.designpatterns.adapter;

/**
 * ADAPTER PATTERN
 * What: Allows incompatible interfaces to work together
 * When to use: When you need to use an existing class with an incompatible interface
 * TARGET INTERFACE - This is what our pizzeria expects
 * Our pizzeria's standard payment processing interface
 */
public interface PaymentProcessor {
    boolean processPayment(double amount, String customerInfo);
    String getTransactionId();
}