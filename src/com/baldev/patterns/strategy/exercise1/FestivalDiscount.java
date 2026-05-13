package com.baldev.patterns.strategy.exercise1;

public class FestivalDiscount implements DiscountStrategy{
    @Override
    public double applyDiscount(double amount) {
         return amount - (amount * 20) / 100;
    }
}
