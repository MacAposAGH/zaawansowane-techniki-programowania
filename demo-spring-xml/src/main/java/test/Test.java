package test;

import writer.IWriter;
import writer.Writer;

public class Test {
    private IWriter writer;
    private String imie;

    public Test() {
        this.writer = null;
    }

    public Test(IWriter writer) {
        this.writer = writer;
    }

    public void setWriter(IWriter writer) {
        this.writer = writer;
    }

    public void setImie(String imie) {
        this.imie = imie;
    }

    public void run() {
        String s = "My name is %s".formatted(imie);
        writer.writer(s);
    }


}