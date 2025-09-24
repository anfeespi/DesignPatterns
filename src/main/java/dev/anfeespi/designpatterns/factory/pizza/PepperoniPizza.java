package dev.anfeespi.designpatterns.factory.pizza;

public class PepperoniPizza implements Pizza {

    @Override
    public void prepare() {
        System.out.println("Preparing Pepperoni: Adding tomato sauce, mozzarella, and pepperoni");
    }

    @Override
    public void bake() {
        System.out.println("Baking Pepperoni for 15 minutes at 230°C");
    }

    @Override
    public void cut() {
        System.out.println("Cutting Pepperoni into 8 slices");
    }

    @Override
    public void box() {
        System.out.println("Boxing Pepperoni pizza");
    }

    @Override
    public String getName() {
        return "Pepperoni Pizza";
    }

    @Override
    public double getPrice() {
        return 15.99;
    }
}