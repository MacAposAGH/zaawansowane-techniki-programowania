package com.example.pizza_delivery.model.bake;

import com.example.pizza_delivery.model.Pizza;

public interface IPizzaBake {
    Pizza bakePizza(String orderBy, String deliverBy);
}
