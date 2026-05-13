package com.baldev.patterns.abstractfactory.practice;

public class Main {
    public static void main(String[] args) {
        GUIFactory factory = FactoryProducer.getGUIFactory(OSType.WINDOWS);
        Button button = factory.createButton();
        Checkbox checkbox = factory.createCheckbox();
        TextBox textbox = factory.createTextbox();
        button.paint();
        checkbox.paint();
        textbox.paint();

        System.out.println("========================================================");

        GUIFactory factory2 = FactoryProducer.getGUIFactory(OSType.LINUX);
        Button button2 = factory2.createButton();
        Checkbox checkbox2 = factory2.createCheckbox();
        TextBox textbox2 = factory2.createTextbox();
        button2.paint();
        checkbox2.paint();
        textbox2.paint();

        System.out.println("========================================================");

        GUIFactory factory3 = FactoryProducer.getGUIFactory(OSType.MAC);
        Button button3 = factory3.createButton();
        Checkbox checkbox3 = factory3.createCheckbox();
        TextBox textbox3 = factory3.createTextbox();
        button3.paint();
        checkbox3.paint();
        textbox3.paint();
    }
}
