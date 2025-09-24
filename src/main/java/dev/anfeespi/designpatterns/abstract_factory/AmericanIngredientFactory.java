package dev.anfeespi.designpatterns.abstract_factory;

import dev.anfeespi.designpatterns.abstract_factory.base_products.Cheese;
import dev.anfeespi.designpatterns.abstract_factory.base_products.Dough;
import dev.anfeespi.designpatterns.abstract_factory.base_products.Sauce;
import dev.anfeespi.designpatterns.abstract_factory.products.CheddarCheese;
import dev.anfeespi.designpatterns.abstract_factory.products.ThickCrustDough;
import dev.anfeespi.designpatterns.abstract_factory.products.TomatoSauce;
import org.springframework.stereotype.Component;

/**
 * Concrete factory for American ingredients
 */
@Component
public class AmericanIngredientFactory implements IngredientFactory {

    @Override
    public Dough createDough() {
        return new ThickCrustDough();
    }

    @Override
    public Sauce createSauce() {
        return new TomatoSauce();
    }

    @Override
    public Cheese createCheese() {
        return new CheddarCheese();
    }
}
