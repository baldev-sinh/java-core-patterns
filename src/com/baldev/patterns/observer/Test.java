package com.baldev.patterns.observer;

public class Test {
    public static void main(String[] args) {

        Stock stock = new Stock();
        stock.register(new WebDisplay());
        stock.register(new MobileDisplay());

        stock.setPrice(100.5);
        stock.setPrice(120.5);
    }
}
