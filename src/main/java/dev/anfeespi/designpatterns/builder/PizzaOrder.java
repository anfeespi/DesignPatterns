package dev.anfeespi.designpatterns.builder;

import java.util.ArrayList;
import java.util.List;

/**
 * BUILDER PATTERN
 * What: Constructs complex objects step by step in execution time
 * When to use: When you need to create objects with many optional parameters
 * Pizza Order class that will be built step by step
 */
public class PizzaOrder {

    private String customerName;
    private String size;
    private String crust;
    private List<String> toppings;
    private boolean extraCheese;
    private boolean delivery;
    private String address;
    private String phone;

    private PizzaOrder() {
        this.toppings = new ArrayList<>();
    }

    // Getters
    public String getCustomerName() { return customerName; }
    public String getSize() { return size; }
    public String getCrust() { return crust; }
    public List<String> getToppings() { return toppings; }
    public boolean hasExtraCheese() { return extraCheese; }
    public boolean isDelivery() { return delivery; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }

    @Override
    public String toString() {
        return String.format("Pizza Order for %s: %s %s crust pizza with toppings: %s, Extra cheese: %s, Delivery: %s",
                customerName, size, crust, toppings, extraCheese, delivery);
    }

    /**
     * Builder class for constructing PizzaOrder objects
     */
    public static class Builder {
        private PizzaOrder order;

        public Builder() {
            this.order = new PizzaOrder();
        }

        public Builder customerName(String name) {
            order.customerName = name;
            return this;
        }

        public Builder size(String size) {
            order.size = size;
            return this;
        }

        public Builder crust(String crust) {
            order.crust = crust;
            return this;
        }

        public Builder addTopping(String topping) {
            order.toppings.add(topping);
            return this;
        }

        public Builder extraCheese(boolean extraCheese) {
            order.extraCheese = extraCheese;
            return this;
        }

        public Builder delivery(boolean delivery) {
            order.delivery = delivery;
            return this;
        }

        public Builder address(String address) {
            order.address = address;
            return this;
        }

        public Builder phone(String phone) {
            order.phone = phone;
            return this;
        }

        public PizzaOrder build() {
            // Validation could be added here
            if (order.customerName == null) {
                throw new IllegalStateException("Customer name is required");
            }
            return order;
        }
    }
}