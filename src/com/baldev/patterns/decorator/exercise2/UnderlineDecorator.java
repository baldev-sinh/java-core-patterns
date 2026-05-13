package com.baldev.patterns.decorator.exercise2;

public class UnderlineDecorator extends TextDecorator{


    public UnderlineDecorator(Text text) {
        super(text);
    }

    @Override
    public String format() {
        return "<u>"+super.format()+"</u>";
    }
}
