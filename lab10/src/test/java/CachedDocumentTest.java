package ucu.edu.ua;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CachedDocumentTest {

    @Test
    void firstCallUsesInnerAndSecondCallUsesCache() {
        Document inner = mock(Document.class);
        when(inner.parse()).thenReturn("from inner");

        String uri = "test://uri";
        CachedDocument cached = new CachedDocument(inner, uri);

        String first = cached.parse();
        String second = cached.parse();

        assertEquals("from inner", first);
        assertEquals("from inner", second);

        // inner.parse() має бути викликаний лише один раз, далі – з кешу
        verify(inner, times(1)).parse();
    }
}
