package dev.anfeespi.designpatterns.decorator;

/**
 * Base pizza implementation
 */
public class BasicPizza implements PizzaComponent {

    @Override
    public String getDescription() {
        return "Basic Pizza";
    }

    @Override
    public double getPrice() {
        return 8.00;
    }
}