package com.example.pizza_delivery.model;

public class Pizza {
    private String name;
    private String bakeBy;
    private String deliverBy;
    private String orderBy;

    public Pizza(String name, String bakeBy, String deliverBy, String orderBy) {
        this.name = name;
        this.bakeBy = "PizzaHut";
        this.deliverBy = deliverBy;
        this.orderBy = orderBy;
    }

    public void printHistory() {
        System.out.printf("""
                Pizza: %s
                Baked by: %s
                Delivered by: %s
                Ordered by: %s""", name, bakeBy, deliverBy, orderBy);
    }
}
