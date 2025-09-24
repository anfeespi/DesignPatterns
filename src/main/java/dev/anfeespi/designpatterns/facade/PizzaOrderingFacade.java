package dev.anfeespi.designpatterns.facade;

import dev.anfeespi.designpatterns.factory.PizzaFactory;
import dev.anfeespi.designpatterns.factory.pizza.Pizza;
import dev.anfeespi.designpatterns.observer.CustomerNotifier;
import dev.anfeespi.designpatterns.observer.KitchenDisplay;
import dev.anfeespi.designpatterns.observer.OrderTracker;
import dev.anfeespi.designpatterns.singleton.PizzaOven;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * FACADE PATTERN
 * What: Provides a simplified interface to a complex subsystem
 * When to use: When you want to hide the complexity of multiple classes behind a simple interface
 * Simplified interface for the entire pizza ordering process
 */
@Component
public class PizzaOrderingFacade {

    @Autowired
    private PizzaFactory pizzaFactory;

    /**
     * Simple method that handles the entire pizza ordering process
     * Hides the complexity of multiple subsystems
     */
    public void orderPizza(String customerName, String phone, String pizzaType) {
        System.out.println("=== Starting Pizza Order Process ===");

        try {
            // 1. Create pizza using Factory pattern
            Pizza pizza = pizzaFactory.createPizza(pizzaType);
            System.out.println("Created: " + pizza.getName() + " - $" + pizza.getPrice());

            // 2. Setup order tracking with Observer pattern
            String orderId = "ORD-" + System.currentTimeMillis();
            OrderTracker tracker = new OrderTracker(orderId);
            tracker.addObserver(new CustomerNotifier(customerName, phone));
            tracker.addObserver(new KitchenDisplay());

            // 3. Get singleton oven instance
            PizzaOven oven = PizzaOven.getInstance();
            if (!oven.isHeated()) {
                oven.heatOven(220);
            }

            // 4. Process the order step by step with notifications
            tracker.updateStatus("PREPARING", "Your pizza is being prepared");
            pizza.prepare();

            tracker.updateStatus("BAKING", "Your pizza is in the oven");
            pizza.bake();
            oven.cookPizza(pizza.getName());

            tracker.updateStatus("READY", "Your pizza is ready for pickup!");
            pizza.cut();
            pizza.box();

            System.out.println("=== Order Complete! Total: $" + pizza.getPrice() + " ===");

        } catch (Exception e) {
            System.out.println("Error processing order: " + e.getMessage());
        }
    }
}