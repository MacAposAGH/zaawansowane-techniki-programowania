package prettifier;

public class OzdobnikInny implements IOzdobnik {
    @Override
    public String prettify(String s) {
        return "+++%s+++".formatted(s);
    }
}
