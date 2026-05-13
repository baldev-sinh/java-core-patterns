package com.baldev.patterns.decorator.practice;

public class Main {
    public static void main(String[] args) {
        Pizza pizza = new FarmHousePizza();
        pizza = new CheeseDecorator(pizza);
        pizza = new MushroomDecorator(pizza);
        pizza = new OlivesDecorator(pizza);

        System.out.println(pizza.getDescription());
        System.out.println(pizza.getCost());
    }
}
