package dev.anfeespi.designpatterns.strategy;

/**
 * Concrete strategy implementations
 */
public class OvenCooking implements CookingStrategy {

    @Override
    public void cook(String pizzaType) {
        System.out.println("Cooking " + pizzaType + " in traditional oven at 220°C");
    }

    @Override
    public int getCookingTime() {
        return 12;
    }

    @Override
    public String getMethod() {
        return "Traditional Oven";
    }
}
