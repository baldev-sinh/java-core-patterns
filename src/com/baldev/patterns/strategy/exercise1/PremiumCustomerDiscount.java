package com.baldev.patterns.strategy.exercise1;

public class PremiumCustomerDiscount implements DiscountStrategy{
    @Override
    public double applyDiscount(double amount) {
        return amount - (amount * 30) / 100;
    }
}
