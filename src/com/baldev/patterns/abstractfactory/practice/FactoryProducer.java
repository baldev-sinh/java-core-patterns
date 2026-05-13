package com.baldev.patterns.abstractfactory.practice;

public class FactoryProducer {
    public static GUIFactory getGUIFactory(OSType factoryType){
        return switch (factoryType){
            case WINDOWS -> new WindowsFactory();
            case MAC -> new MacFactory();
            case LINUX -> new LinuxFactory();
            default -> throw new IllegalArgumentException("Unknown factory type received: "+factoryType);
        };
    }
}
