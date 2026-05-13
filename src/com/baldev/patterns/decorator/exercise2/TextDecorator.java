package com.baldev.patterns.decorator.exercise2;

public  class TextDecorator implements Text{

    protected Text text;

    public TextDecorator(Text text) {
        this.text = text;
    }

    @Override
    public String format() {
        return text.format();
    }
}
