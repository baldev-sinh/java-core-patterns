package com.baldev.patterns.abstractfactory.practice;

public class LinuxFactory implements GUIFactory{
    @Override
    public Button createButton() {
        return new LinuxButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new LinuxCheckbox();
    }

    @Override
    public TextBox createTextbox() {
        return new LinuxTextBox();
    }
}
