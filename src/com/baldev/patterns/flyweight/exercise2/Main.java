package com.baldev.patterns.flyweight.exercise2;

public class Main {
    public static void main(String[] args) {

        CoffeeType coffeeType = CoffeeFactory.getCoffeeType("Latte", 200.0, 10);

        Coffee coffee1 = new Coffee(1, "Baldevsinh Parmar", coffeeType);
        Coffee coffee2 = new Coffee(1, "Sanajysinh Parmar", coffeeType);

        System.out.println(coffee1.toString());
        System.out.println(coffee2.toString());

        CoffeeType latte1 = CoffeeFactory.getCoffeeType("Latte", 200.0, 10);
        CoffeeType latte2 = CoffeeFactory.getCoffeeType("Latte", 200.0, 10);

        System.out.println(latte1 == latte2); // true

    }
}
