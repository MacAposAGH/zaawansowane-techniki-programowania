package com.example.demo;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Tuple tuple = context.getBean(Tuple.class);

        Employee employee = context.getBean(Employee.class);
        employee.setTuple(tuple);

        Company company = context.getBean(Company.class);
        company.setName("Big Company");
        company.showEmployeeInfo();

        context.close();
    }
}