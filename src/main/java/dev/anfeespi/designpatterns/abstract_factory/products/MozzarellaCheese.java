package dev.anfeespi.designpatterns.abstract_factory.products;

import dev.anfeespi.designpatterns.abstract_factory.base_products.Cheese;

public class MozzarellaCheese implements Cheese {
    @Override
    public String getType() {
        return "Fresh Mozzarella";
    }
}