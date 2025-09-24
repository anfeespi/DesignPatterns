package dev.anfeespi.designpatterns.factory.pizza;

/**
 * Concrete Pizza implementations
 */
public class MargheritaPizza implements Pizza {

    @Override
    public void prepare() {
        System.out.println("Preparing Margherita: Adding tomato sauce, mozzarella, and basil");
    }

    @Override
    public void bake() {
        System.out.println("Baking Margherita for 12 minutes at 220°C");
    }

    @Override
    public void cut() {
        System.out.println("Cutting Margherita into 8 slices");
    }

    @Override
    public void box() {
        System.out.println("Boxing Margherita pizza");
    }

    @Override
    public String getName() {
        return "Margherita Pizza";
    }

    @Override
    public double getPrice() {
        return 12.99;
    }
}