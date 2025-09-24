package dev.anfeespi.designpatterns.abstract_factory;

import dev.anfeespi.designpatterns.abstract_factory.base_products.Cheese;
import dev.anfeespi.designpatterns.abstract_factory.base_products.Dough;
import dev.anfeespi.designpatterns.abstract_factory.base_products.Sauce;

/**
 * ABSTRACT FACTORY PATTERN
 * What: Creates families of related objects without specifying their concrete classes
 * When to use: When you need to create multiple related objects that work together
 * Ingredient interfaces - each ingredient family will implement these
 */
public interface IngredientFactory {
    Dough createDough();
    Sauce createSauce();
    Cheese createCheese();
}