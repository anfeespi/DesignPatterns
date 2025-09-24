package dev.anfeespi.designpatterns.strategy;

/**
 * STRATEGY PATTERN
 * What: Defines a family of algorithms and makes them interchangeable
 * When to use: When you have multiple ways to perform a task
 * Strategy interface for different cooking methods
 */
public interface CookingStrategy {
    void cook(String pizzaType);
    int getCookingTime();
    String getMethod();
}