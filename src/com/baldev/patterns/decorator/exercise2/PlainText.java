package com.baldev.patterns.decorator.exercise2;

public class PlainText implements Text{
    private String message;

    public PlainText(String message) {
        this.message = message;
    }


    @Override
    public String format() {
        return message;
    }

}
