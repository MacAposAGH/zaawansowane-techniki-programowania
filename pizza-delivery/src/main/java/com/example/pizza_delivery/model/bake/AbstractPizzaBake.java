package com.example.pizza_delivery.model.bake;

import org.springframework.beans.factory.annotation.Autowired;

public class AbstractPizzaBake {

    protected String bakedBy;

    @Autowired
    public void setBakedBy(String bakedBy) {
        this.bakedBy = bakedBy;
    }
}
