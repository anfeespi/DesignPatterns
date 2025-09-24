package dev.anfeespi.designpatterns.abstract_factory.products;

import dev.anfeespi.designpatterns.abstract_factory.base_products.Sauce;

public class TomatoSauce implements Sauce {
    @Override
    public String getType() {
        return "Tomato Sauce";
    }
}