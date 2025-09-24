package dev.anfeespi.designpatterns.strategy;

public class WoodFiredCooking implements CookingStrategy {

    @Override
    public void cook(String pizzaType) {
        System.out.println("Cooking " + pizzaType + " in wood-fired oven at 400°C");
    }

    @Override
    public int getCookingTime() {
        return 8;
    }

    @Override
    public String getMethod() {
        return "Wood-Fired Oven";
    }
}
