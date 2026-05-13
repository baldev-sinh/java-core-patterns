package com.baldev.patterns.abstractfactory.practice;

public interface GUIFactory {
    Button createButton();
    Checkbox createCheckbox();
    TextBox createTextbox();
}
