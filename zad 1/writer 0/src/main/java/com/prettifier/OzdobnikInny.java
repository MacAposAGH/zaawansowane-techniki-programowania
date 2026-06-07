package com.prettifier;

public class OzdobnikInny implements IOzdobnik {
    @Override
    public String prettify(String ozdob) {
        return "+++%s+++".formatted(ozdob);
    }
}
