package dev.anfeespi.designpatterns.factory.pizza;

/**
 * FACTORY PATTERN
 * What: Creates objects without specifying their exact class
 * When to use: When you need to create objects based on conditions or parameters
 * Pizza interface that all pizzas must implement
 */
public interface Pizza {
    void prepare();
    void bake();
    void cut();
    void box();
    String getName();
    double getPrice();
}