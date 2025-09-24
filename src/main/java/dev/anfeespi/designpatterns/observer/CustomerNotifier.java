package dev.anfeespi.designpatterns.observer;

/**
 * Concrete observer implementations
 */
public class CustomerNotifier implements OrderObserver {

    private String customerName;
    private String phone;

    public CustomerNotifier(String customerName, String phone) {
        this.customerName = customerName;
        this.phone = phone;
    }

    @Override
    public void update(String orderId, String status, String message) {
        System.out.printf("SMS to %s (%s): Order %s - %s: %s%n",
                customerName, phone, orderId, status, message);
    }
}