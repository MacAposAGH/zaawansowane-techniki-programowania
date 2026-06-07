package com.example.pizza_delivery;

import com.example.pizza_delivery.model.bake.PizzaFunghi;
import com.example.pizza_delivery.model.delivery.DeliveryByCar;
import com.example.pizza_delivery.model.order.OrderByEmail;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public String getPizzaBakeBy() {
        return "PizzaHut";
    }

    @Bean
    public PizzaFunghi getPizzaBake() {
        return new PizzaFunghi();
    }

    @Bean
    public DeliveryByCar getPizzaDelivery() {
        return new DeliveryByCar();
    }

    @Bean
    public OrderByEmail getPizzaOrder() {
        return new OrderByEmail(getPizzaDelivery());
    }
}
