package dev.anfeespi.designpatterns.decorator;

/**
 * Concrete decorators for different toppings
 */
public class CheeseDecorator extends ToppingDecorator {

    public CheeseDecorator(PizzaComponent pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Extra Cheese";
    }

    @Override
    public double getPrice() {
        return pizza.getPrice() + 1.50;
    }
}