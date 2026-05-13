package com.baldev.patterns.factory.assignment;

public class PersonFactory {
    public static Person createPerson(String type){
        return switch (type){
            case "male" -> new Male();
            case "female" -> new Female();
            default -> null;
        };
    }
}
