package com.example.pizza_delivery.model;


import com.example.pizza_delivery.model.order.IPizzaOrder;

public class Consumer {
    private IPizzaOrder pizzaOrder;


    public Consumer(IPizzaOrder pizzaOrder) {
        this.pizzaOrder = pizzaOrder;
    }

    public void orderPizza() {
        Pizza pizza = pizzaOrder.orderPizza();
        pizza.printHistory();
    }

}
