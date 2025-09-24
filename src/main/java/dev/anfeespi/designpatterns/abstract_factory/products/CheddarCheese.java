package dev.anfeespi.designpatterns.abstract_factory.products;

import dev.anfeespi.designpatterns.abstract_factory.base_products.Cheese;

public class CheddarCheese implements Cheese {
    @Override
    public String getType() {
        return "Cheddar Cheese";
    }
}