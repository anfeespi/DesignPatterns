package dev.anfeespi.designpatterns.decorator;

/**
 * DECORATOR PATTERN
 * What: Adds new functionality to objects dynamically without altering their structure
 * When to use: When you want to add features to objects without creating many subclasses
 * Base pizza interface for decorator pattern
 */
public interface PizzaComponent {
    String getDescription();
    double getPrice();
}