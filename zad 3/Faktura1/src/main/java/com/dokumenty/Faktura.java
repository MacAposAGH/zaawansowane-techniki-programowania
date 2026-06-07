package com.dokumenty;

import com.magazyn.Towar;
import com.rabaty.ObliczCenePoRabacie;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;

public class Faktura {
    Date dataSprzedazy;
    String kontrahent;
    ArrayList<Pozycja> pozycje;
    double suma;
    ObliczCenePoRabacie obliczCenePoRabacie;

    public Faktura(ObliczCenePoRabacie obliczCenePoRabacie) {
        this.obliczCenePoRabacie = obliczCenePoRabacie;
        this.dataSprzedazy = Calendar.getInstance().getTime();
        this.pozycje = new ArrayList<>();
        this.suma = 0;
    }

    public void dodajPozycje(Towar towar, double ilosc) {
        pozycje.add(new Pozycja(towar, ilosc));
        this.przeliczSume();
    }

    public double getSuma() {
        return suma;
    }

    public Date getDataSprzedazy() {
        return dataSprzedazy;
    }

    //jak sie zmieni cos na fakturze to trzeba wywolac te metode
    private void przeliczSume() {
        Iterator<Pozycja> iteratorPozycji = pozycje.iterator();
        Pozycja pozycja;
        suma = 0;
        while (iteratorPozycji.hasNext()) {
            pozycja = iteratorPozycji.next();
            suma += pozycja.getWartosc();
        }
        suma = obliczCenePoRabacie.obliczCenePoRabacie(suma);
    }

    public Iterator<Pozycja> getIteratorPozycji() {
        return pozycje.iterator();
    }

    public String getKontrahent() {
        return this.kontrahent;
    }

    public void setKontrahent(String kontrahent) {
        this.kontrahent = kontrahent;
    }
}
