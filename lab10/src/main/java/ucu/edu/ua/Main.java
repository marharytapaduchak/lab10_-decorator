package ucu.edu.ua;

public class Main {
    public static void main(String[] args) {
        String gcsPath = "gs://your-bucket/your-image.png";

        Document doc = new SmartDocument(gcsPath);
        Document timed = new TimedDocument(doc);
        Document cached = new CachedDocument(timed, gcsPath);

        // перший виклик: піде в Google Vision, збереже в SQLite
        String text1 = cached.parse();
        System.out.println(text1);

        // другий виклик: має взяти з кешу, не дзвонячи в Google
        String text2 = cached.parse();
        System.out.println(text2);
    }
}
