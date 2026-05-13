package com.baldev.patterns.factory;

public class PizzaFactory {

    public static Pizza createPizza(String type){
        return switch (type){
            case "cheese" ->  new CheesePizza();
            case "chicken" ->  new ChickenPizza();
            case "veggie" ->  new VeggiePizza();
            default -> null;
        };
    }
}
