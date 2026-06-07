package com.example.demo;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.example.demo")
public class AppConfig {
    @Bean
    public YearOfEmployment getYearOfEmployment() {
        return new YearOfEmployment(2026);
    }

    @Bean
    public Partner getPartner() {
        Partner partner = new Partner();
        partner.setName("Mirmił");
        return partner;
    }

    @Bean
    public IEmployee getEmployee() {
        return new Employee(getYearOfEmployment(), getPartner());
    }

    @Bean
    public String getName() {
        return "Zlomex";
    }

    @Bean
    public Tuple getTuple() {
        return new Tuple("Zuba", "Nowak");
    }
}