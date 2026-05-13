package com.baldev.patterns.decorator.exercise2;

public class Main {
    public static void main(String[] args) {

        Text text = new PlainText("Baldev");
        text = new BoldDecorator(text);
        text = new ItalicDecorator(text);
        text = new UnderlineDecorator(text);

        System.out.println( text.format());
    }
}
