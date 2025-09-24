package dev.anfeespi.designpatterns.abstract_factory.products;

import dev.anfeespi.designpatterns.abstract_factory.base_products.Dough;

public class ThinCrustDough implements Dough {
    @Override
    public String getType() {
        return "Thin Crust Italian Dough";
    }
}