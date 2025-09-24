package dev.anfeespi.designpatterns.observer;

/**
 * OBSERVER PATTERN
 * What: Defines a one-to-many dependency between objects
 * When to use: When changes to one object require updating multiple dependent objects
 * Observer interface for order status updates
 */
public interface OrderObserver {
    void update(String orderId, String status, String message);
}