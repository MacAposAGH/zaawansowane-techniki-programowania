package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Company {

    private final IEmployee employee;
    private String name;

    // Constructor based DI
    @Autowired
    public Company(IEmployee employee, String name) {
        this.employee = employee;
        this.name = name;
    }

    @Autowired
    public void setName(String name) {
        this.name = name;
    }

    public void showEmployeeInfo() {
        System.out.printf("%s: We will ask our Employee to introduce himself.\n", name);
        employee.showEmployeeInfo();
    }

}