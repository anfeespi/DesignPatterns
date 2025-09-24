package dev.anfeespi.designpatterns.observer;

public class DeliveryTracker implements OrderObserver {

    @Override
    public void update(String orderId, String status, String message) {
        if ("OUT_FOR_DELIVERY".equals(status) || "DELIVERED".equals(status)) {
            System.out.printf("DELIVERY TRACKER: Order %s - %s: %s%n",
                    orderId, status, message);
        }
    }
}