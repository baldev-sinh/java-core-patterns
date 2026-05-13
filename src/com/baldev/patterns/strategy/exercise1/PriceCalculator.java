package com.baldev.patterns.strategy.exercise1;

import com.baldev.patterns.strategy.PaymentStrategy;

public class PriceCalculator {
    private DiscountStrategy discountStrategy;

    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public double calculate(double amount){
        if(discountStrategy == null){
            throw new IllegalStateException("Discount strategy not selected");
        }

        return discountStrategy.applyDiscount(amount);
    }
}
