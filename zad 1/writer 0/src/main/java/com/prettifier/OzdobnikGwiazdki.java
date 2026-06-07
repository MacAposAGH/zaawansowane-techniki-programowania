package com.prettifier;

public class OzdobnikGwiazdki implements IOzdobnik {
    @Override
    public String prettify(String ozdob) {
        return "***%s***".formatted(ozdob);
    }
}
