package com.baldev.patterns.abstractfactory.practice;

public class WindowsTextBox implements TextBox{

    @Override
    public void paint() {
        System.out.println("Rendering Windows TextBox");
    }
}
