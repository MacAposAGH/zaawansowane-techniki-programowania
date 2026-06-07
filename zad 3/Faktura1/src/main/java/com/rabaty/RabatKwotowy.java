package com.rabaty;

public class RabatKwotowy implements ObliczCenePoRabacie {
    @Override
    public double obliczCenePoRabacie(double cena) {
        double discount = 5;
        return Math.max(0, cena - discount);
    }
}
