package com.example.pizza_delivery;

import com.example.pizza_delivery.model.Consumer;
import com.example.pizza_delivery.model.bake.PizzaFunghi;
import com.example.pizza_delivery.model.delivery.DeliveryByCar;
import com.example.pizza_delivery.model.order.OrderByEmail;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        String bakedBy = context.getBean(String.class);
        PizzaFunghi pizzaBake = context.getBean(PizzaFunghi.class);
        pizzaBake.setBakedBy(bakedBy);

        DeliveryByCar pizzaDelivery = context.getBean(DeliveryByCar.class);
        pizzaDelivery.setPizzaBake(pizzaBake);

        OrderByEmail orderBy = context.getBean(OrderByEmail.class);

        Consumer consumer = new Consumer(orderBy);
        consumer.orderPizza();

        context.close();
    }
}
