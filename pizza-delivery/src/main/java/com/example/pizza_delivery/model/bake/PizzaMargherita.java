package com.example.pizza_delivery.model.bake;

import com.example.pizza_delivery.model.Pizza;

public class PizzaMargherita extends AbstractPizzaBake implements IPizzaBake {

    @Override
    public Pizza bakePizza(String orderBy, String deliverBy) {
        return new Pizza("Margherita", bakedBy, orderBy, deliverBy);
    }
}
