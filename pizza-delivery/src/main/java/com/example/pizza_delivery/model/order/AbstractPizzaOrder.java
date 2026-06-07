package com.example.pizza_delivery.model.order;

import com.example.pizza_delivery.model.delivery.IPizzaDelivery;

public class AbstractPizzaOrder {
    protected IPizzaDelivery pizzaDelivery;

    public AbstractPizzaOrder(IPizzaDelivery pizzaDelivery) {
        this.pizzaDelivery = pizzaDelivery;
    }

}
