package dev.anfeespi.designpatterns.observer;


public class KitchenDisplay implements OrderObserver {

    @Override
    public void update(String orderId, String status, String message) {
        System.out.printf("KITCHEN DISPLAY: Order %s updated to %s - %s%n",
                orderId, status, message);
    }
}