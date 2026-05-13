package com.baldev.patterns.abstractfactory.practice;

public class WindowsButton implements Button{

    @Override
    public void paint() {
        System.out.println("Rendering Windows Button");
    }
}
