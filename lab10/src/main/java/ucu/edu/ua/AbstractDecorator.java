package ucu.edu.ua;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class AbstractDecorator implements Document {
    protected final Document document;   // обгорнутий документ

    @Override
    public String parse() {
        // базова поведінка декоратора — просто делегувати
        return document.parse();
    }
}
