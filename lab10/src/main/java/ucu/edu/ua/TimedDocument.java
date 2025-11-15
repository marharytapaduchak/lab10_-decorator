package ucu.edu.ua;

public class TimedDocument extends AbstractDecorator {

    public TimedDocument(Document document) {
        super(document);
    }

    @Override
    public String parse() {
        long start = System.currentTimeMillis();
        String result = super.parse();
        long end = System.currentTimeMillis();

        long duration = end - start;
        System.out.println("Parsing took " + duration + " ms");

        return result;
    }
}
