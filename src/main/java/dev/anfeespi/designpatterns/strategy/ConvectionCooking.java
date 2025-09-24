package dev.anfeespi.designpatterns.strategy;

public class ConvectionCooking implements CookingStrategy {

    @Override
    public void cook(String pizzaType) {
        System.out.println("Cooking " + pizzaType + " in convection oven at 200°C with fan");
    }

    @Override
    public int getCookingTime() {
        return 10;
    }

    @Override
    public String getMethod() {
        return "Convection Oven";
    }
}
