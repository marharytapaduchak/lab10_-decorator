package ucu.edu.ua;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class TimedDocumentTest {

    @Test
    void parseDelegatesToWrappedDocument() {
        Document inner = mock(Document.class);
        when(inner.parse()).thenReturn("hello");

        TimedDocument timed = new TimedDocument(inner);
        String result = timed.parse();

        assertEquals("hello", result);
        verify(inner, times(1)).parse();
    }
}
