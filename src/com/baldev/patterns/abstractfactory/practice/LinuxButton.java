package com.baldev.patterns.abstractfactory.practice;

public class LinuxButton implements Button{

    @Override
    public void paint() {
        System.out.println("Rendering Linux Button");
    }
}
