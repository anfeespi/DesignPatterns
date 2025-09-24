package dev.anfeespi.designpatterns.singleton;

import org.springframework.stereotype.Component;

/**
 * SINGLETON PATTERN
 * What: Ensures a class has only one instance and provides global access to it
 * When to use: When you need exactly one instance (like a pizza oven, database connection, logger)
 * In our pizzeria: Only one main oven should exist to control cooking operations
 */
@Component//This annotation makes Spring charge this first than another classes
/*
 1. @SpringBootApplication
 2. @Config
 3. @Controller / @RestController
 4. @Service
 5. @Repository
 6. @Component <- Everything extends from here :)
 */
public class PizzaOven {
    private static PizzaOven instance;
    private boolean isHeated = false;
    private int temperature = 0;

    private PizzaOven() {
        // Private constructor prevents external instantiation
        System.out.println("Pizza oven initialized!");
    }

    /**
     * Gets the single instance of the pizza oven
     * Thread-safe implementation
     */
    public static synchronized PizzaOven getInstance() {
        if (instance == null) {
            instance = new PizzaOven();
        }
        return instance;
    }

    public void heatOven(int temperature) {
        this.temperature = temperature;
        this.isHeated = true;
        System.out.println("Oven heated to " + temperature + "°C");
    }

    public void cookPizza(String pizzaType) {
        if (isHeated) {
            System.out.println("Cooking " + pizzaType + " at " + temperature + "°C");
        } else {
            System.out.println("Please heat the oven first!");
        }
    }

    public boolean isHeated() {
        return isHeated;
    }
}