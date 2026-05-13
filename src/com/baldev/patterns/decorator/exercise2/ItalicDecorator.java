package com.baldev.patterns.decorator.exercise2;

public class ItalicDecorator extends TextDecorator{

    public ItalicDecorator(Text text) {
        super(text);
    }

    @Override
    public String format() {
        return "<i>" + super.format() + "</i>";
    }
}
