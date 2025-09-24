package dev.anfeespi.designpatterns.decorator;

public class PepperoniDecorator extends ToppingDecorator {

    public PepperoniDecorator(PizzaComponent pizza) {
        super(pizza);
    }

    @Override
    public String getDescription() {
        return pizza.getDescription() + ", Pepperoni";
    }

    @Override
    public double getPrice() {
        return pizza.getPrice() + 2.00;
    }
}