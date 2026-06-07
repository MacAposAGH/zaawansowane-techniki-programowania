package com.example.pizza_delivery.model.delivery;

import com.example.pizza_delivery.model.bake.IPizzaBake;
import org.springframework.beans.factory.annotation.Autowired;

public abstract class AbstractPizzaDelivery {
    protected IPizzaBake pizzaBake;

    @Autowired
    public void setPizzaBake(IPizzaBake pizzaBake) {
        this.pizzaBake = pizzaBake;
    }
}
