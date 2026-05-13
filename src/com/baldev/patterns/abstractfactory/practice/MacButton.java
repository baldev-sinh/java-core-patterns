package com.baldev.patterns.abstractfactory.practice;

public class MacButton implements Button{

    @Override
    public void paint() {
        System.out.println("Rendering Mac Button");
    }
}
