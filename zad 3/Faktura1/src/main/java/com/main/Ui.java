package com.main;

import com.dokumenty.Faktura;
import com.dokumenty.Pozycja;
import com.magazyn.Towar;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Calendar;
import java.util.Iterator;


@SpringBootApplication
public class Ui {

    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans-constructor.xml");
        BeanFactory factory = (BeanFactory) context;
        Faktura faktura = (Faktura) factory.getBean("faktura");

        Calendar teraz = Calendar.getInstance();

        //Tworzymy towary
        Towar t1 = new Towar(10, "buty");
        Towar t2 = new Towar(2, "skarpety");

        //I przykladowa fakture
        Faktura f = (Faktura) factory.getBean("faktura");
        f.dodajPozycje(t1, 3);
        f.dodajPozycje(t2, 5);

        wypiszFakture(f);
    }

    private static void wypiszFakture(Faktura faktura) {
        System.out.println("=====================================================");
        System.out.println("FA z dnia: " + faktura.getDataSprzedazy().toString());
        System.out.println("Wystawiona dla: " + faktura.getKontrahent());
        System.out.println("Na kwote: " + faktura.getSuma());
        Iterator<Pozycja> iteratorPozycji = faktura.getIteratorPozycji();
        while (iteratorPozycji.hasNext()) {
            Pozycja pozycja = iteratorPozycji.next();
            System.out.println("Towar: " + pozycja.getNazwa() + " Ilosc: " + pozycja.getIlosc() + " Wartosc:" + pozycja.getWartosc());
        }
        System.out.println("=====================================================");
    }

}
