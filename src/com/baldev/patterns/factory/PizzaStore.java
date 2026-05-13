package com.baldev.patterns.factory;

public class PizzaStore {
    public Pizza orderPizza(String type) {
        Pizza p = PizzaFactory.createPizza("cheese");
        p.prepare();
        p.bake();
        p.cut();

        return p;
    }
}
