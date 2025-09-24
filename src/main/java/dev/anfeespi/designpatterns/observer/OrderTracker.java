package dev.anfeespi.designpatterns.observer;

import java.util.ArrayList;
import java.util.List;

/**
 * Subject class that manages order status and notifies observers
 */
public class OrderTracker {

    private List<OrderObserver> observers;
    private String orderId;
    private String status;

    public OrderTracker(String orderId) {
        this.orderId = orderId;
        this.observers = new ArrayList<>();
        this.status = "CREATED";
    }

    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(OrderObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers(String message) {
        for (OrderObserver observer : observers) {
            observer.update(orderId, status, message);
        }
    }

    public void updateStatus(String newStatus, String message) {
        this.status = newStatus;
        notifyObservers(message);
    }

    public String getStatus() {
        return status;
    }
}