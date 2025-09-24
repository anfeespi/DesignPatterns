package dev.anfeespi.designpatterns.decorator;

public class MushroomDecorator extends ToppingDecorator {

    public MushroomDecorator(PizzaComponent pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Mushrooms";
    }

    @Override
    public double getPrice() {
        return pizza.getPrice() + 1.25;
    }
}