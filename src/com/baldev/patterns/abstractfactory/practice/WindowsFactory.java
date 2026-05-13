package com.baldev.patterns.abstractfactory.practice;

public class WindowsFactory implements GUIFactory {

    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new WindowsCheckbox();
    }

    @Override
    public TextBox createTextbox() {
        return new WindowsTextBox();
    }
}
