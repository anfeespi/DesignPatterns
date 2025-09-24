package dev.anfeespi.designpatterns.strategy;

import org.springframework.stereotype.Component;

/**
 * Context class that uses different cooking strategies
 */
@Component
public class PizzaChef {

    private CookingStrategy cookingStrategy;

    public void setCookingStrategy(CookingStrategy strategy) {
        this.cookingStrategy = strategy;
    }

    public void cookPizza(String pizzaType) {
        if (cookingStrategy == null) {
            throw new IllegalStateException("No cooking strategy set!");
        }

        System.out.println("Using " + cookingStrategy.getMethod() + " cooking method");
        cookingStrategy.cook(pizzaType);
        System.out.println("Estimated cooking time: " + cookingStrategy.getCookingTime() + " minutes");
    }
}