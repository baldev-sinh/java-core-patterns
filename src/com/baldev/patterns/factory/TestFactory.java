package com.baldev.patterns.factory;

public class TestFactory {
    public static void main(String[] args) {
        PizzaStore ps = new PizzaStore();
        ps.orderPizza("veggie");
    }
}
