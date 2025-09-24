package dev.anfeespi.designpatterns.factory;

import dev.anfeespi.designpatterns.factory.pizza.MargheritaPizza;
import dev.anfeespi.designpatterns.factory.pizza.PepperoniPizza;
import dev.anfeespi.designpatterns.factory.pizza.Pizza;
import dev.anfeespi.designpatterns.factory.pizza.VeggiePizza;
import org.springframework.stereotype.Component;

/**
 * Factory class that creates different types of pizzas
 */
@Component
public class PizzaFactory {

    /**
     * Creates a pizza based on the type specified
     * This centralizes object creation logic
     */
    public Pizza createPizza(String type) {
        switch (type.toLowerCase()) {
            case "margherita":
                return new MargheritaPizza();
            case "pepperoni":
                return new PepperoniPizza();
            case "veggie":
                return new VeggiePizza();
            default:
                throw new IllegalArgumentException("Unknown pizza type: " + type);
        }
    }
}