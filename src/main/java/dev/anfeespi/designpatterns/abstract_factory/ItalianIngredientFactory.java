package dev.anfeespi.designpatterns.abstract_factory;

import dev.anfeespi.designpatterns.abstract_factory.base_products.Cheese;
import dev.anfeespi.designpatterns.abstract_factory.base_products.Dough;
import dev.anfeespi.designpatterns.abstract_factory.base_products.Sauce;
import dev.anfeespi.designpatterns.abstract_factory.products.MarinaraSauce;
import dev.anfeespi.designpatterns.abstract_factory.products.MozzarellaCheese;
import dev.anfeespi.designpatterns.abstract_factory.products.ThinCrustDough;
import org.springframework.stereotype.Component;

/**
 * Concrete factory for Italian ingredients
 */
@Component
public class ItalianIngredientFactory implements IngredientFactory {

    @Override
    public Dough createDough() {
        return new ThinCrustDough();
    }

    @Override
    public Sauce createSauce() {
        return new MarinaraSauce();
    }

    @Override
    public Cheese createCheese() {
        return new MozzarellaCheese();
    }
}