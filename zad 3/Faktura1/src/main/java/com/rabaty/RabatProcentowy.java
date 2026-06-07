package com.rabaty;

public class RabatProcentowy implements ObliczCenePoRabacie {
    @Override
    public double obliczCenePoRabacie(double cena) {
        double discount = 50;
        return cena * (1 - (discount / 100));
    }
}
