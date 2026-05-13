package com.baldev.patterns.flyweight.exercise2;

public class CoffeeType {
    private final String name;
    private final double price;
    private final int size;

    public CoffeeType(String name, double price, int size) {
        this.name = name;
        this.price = price;
        this.size = size;
    }

    @Override
    public String toString() {
        return "CoffeeType{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", size=" + size +
                '}';
    }
}
