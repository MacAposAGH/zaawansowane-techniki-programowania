package com.example.pizza_delivery.model.delivery;

import com.example.pizza_delivery.model.Pizza;

public interface IPizzaDelivery {
    Pizza deliverPizza(String orderBy);
}
