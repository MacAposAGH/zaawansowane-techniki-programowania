package com.writer;

import com.prettifier.IOzdobnik;

public class NiceWriter implements IWriter {
    private IOzdobnik prettifier;

    public void writer(String s) {
        System.out.println("The string is: " + (prettifier == null ? s : prettifier.prettify(s)));
        System.out.print(" Thank you for your attention");
    }

    public void setPrettifier(IOzdobnik prettifier) {
        this.prettifier = prettifier;
    }
}