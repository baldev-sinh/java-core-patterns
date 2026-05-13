package com.baldev.patterns.abstractfactory.practice;

public class LinuxTextBox implements TextBox{

    @Override
    public void paint() {
        System.out.println("Rendering Linux TextBox");
    }
}
