package com.baldev.patterns.abstractfactory.practice;

public class MacFactory implements GUIFactory {

    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new MacCheckbox();
    }

    @Override
    public TextBox createTextbox() {
        return new MacTextBox();
    }
}
