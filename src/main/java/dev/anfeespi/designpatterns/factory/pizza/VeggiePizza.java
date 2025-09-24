package dev.anfeespi.designpatterns.factory.pizza;

public class VeggiePizza implements Pizza {

    @Override
    public void prepare() {
        System.out.println("Preparing Veggie: Adding tomato sauce, mozzarella, peppers, mushrooms, onions");
    }

    @Override
    public void bake() {
        System.out.println("Baking Veggie for 14 minutes at 210°C");
    }

    @Override
    public void cut() {
        System.out.println("Cutting Veggie into 8 slices");
    }

    @Override
    public void box() {
        System.out.println("Boxing Veggie pizza");
    }

    @Override
    public String getName() {
        return "Veggie Pizza";
    }

    @Override
    public double getPrice() {
        return 13.99;
    }
}