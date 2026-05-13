package com.baldev.patterns.abstractfactory.practice;

public class MacTextBox implements TextBox{

    @Override
    public void paint() {
        System.out.println("Rendering Mac TextBox");
    }
}
