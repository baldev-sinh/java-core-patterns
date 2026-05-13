package com.baldev.patterns.strategy.exercise1;

public class NoDiscount implements DiscountStrategy{

    @Override
    public double applyDiscount(double amount) {
        return amount;
    }
}
