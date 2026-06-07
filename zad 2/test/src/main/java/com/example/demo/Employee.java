package com.example.demo;

import java.time.LocalDate;

public class Employee implements IEmployee {
    private Tuple tuple;
    private final Partner partner;
    private final YearOfEmployment year;

    public Employee(YearOfEmployment year, Partner partner) {
        this.year = year;
        this.partner = partner;
    }

    public void setTuple(Tuple tuple) {
        this.tuple = tuple;
    }

    @Override
    public void showEmployeeInfo() {
        System.out.printf(
                """
                        My name is %s %s, I am an Employee.
                        I have been working %s year(s).
                        I am %s%n""",
                tuple.name(), tuple.surname(),
                LocalDate.now().getYear() - year.value(),
                partner == null || partner.getName() == null || partner.getName().isBlank() ? "single" :
                        "married to " + partner.getName());
    }

}