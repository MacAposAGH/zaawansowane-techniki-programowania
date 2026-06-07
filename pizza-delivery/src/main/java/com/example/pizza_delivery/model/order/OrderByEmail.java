package com.example.pizza_delivery.model.order;

import com.example.pizza_delivery.model.Pizza;
import com.example.pizza_delivery.model.delivery.IPizzaDelivery;

public class OrderByEmail extends AbstractPizzaOrder implements IPizzaOrder {

    public OrderByEmail(IPizzaDelivery pizzaDelivery) {
        super(pizzaDelivery);
    }

    @Override
    public Pizza orderPizza() {
        return pizzaDelivery.deliverPizza("email");
    }
}
