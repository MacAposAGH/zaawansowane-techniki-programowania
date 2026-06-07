package prettifier;

public class OzdobnikGwiazdki implements IOzdobnik {
    @Override
    public String prettify(String s) {
        return "***%s***".formatted(s);
    }
}
