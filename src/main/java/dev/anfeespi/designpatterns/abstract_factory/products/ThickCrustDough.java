package dev.anfeespi.designpatterns.abstract_factory.products;

import dev.anfeespi.designpatterns.abstract_factory.base_products.Dough;

public class ThickCrustDough implements Dough {
    @Override
    public String getType() {
        return "Thick Crust American Dough";
    }
}