package dev.anfeespi.designpatterns.decorator;

/**
 * Abstract decorator class
 */
public abstract class ToppingDecorator implements PizzaComponent {
    protected PizzaComponent pizza;

    public ToppingDecorator(PizzaComponent pizza) {
        this.pizza = pizza;
    }

    @Override
    public String getDescription() {
        return pizza.getDescription();
    }

    @Override
    public double getPrice() {
        return pizza.getPrice();
    }
}