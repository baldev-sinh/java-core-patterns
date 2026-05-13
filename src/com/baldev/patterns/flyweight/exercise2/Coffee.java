package com.baldev.patterns.flyweight.exercise2;

public class Coffee {
    private final int tableNumber;
    private final String customerName;
    private final CoffeeType coffeeType;

    public Coffee(int tableNumber, String customerName, CoffeeType coffeeType) {
        this.tableNumber = tableNumber;
        this.customerName = customerName;
        this.coffeeType = coffeeType;
    }

    @Override
    public String toString() {
        return "Coffee{" +
                "tableNumber=" + tableNumber +
                ", customerName='" + customerName + '\'' +
                ", coffeeType=" + coffeeType +
                '}';
    }
}
