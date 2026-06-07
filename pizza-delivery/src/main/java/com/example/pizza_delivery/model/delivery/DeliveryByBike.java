package com.example.pizza_delivery.model.delivery;

import com.example.pizza_delivery.model.Pizza;

public class DeliveryByBike extends AbstractPizzaDelivery implements IPizzaDelivery {

    @Override
    public Pizza deliverPizza(String orderBy) {
        return pizzaBake.bakePizza(orderBy, "car");
    }
}
