package com.baldev.patterns.decorator.exercise2;

public class BoldDecorator extends TextDecorator{

    public BoldDecorator(Text text) {
        super(text);
    }

    @Override
    public String format() {
        return "<b>" + super.format() + "</b>";
    }
}
