package com.baldev.patterns.abstractfactory.practice;

public class LinuxCheckbox implements Checkbox {

    @Override
    public void paint() {
        System.out.println("Rendering Linux Checkbox");
    }
}
