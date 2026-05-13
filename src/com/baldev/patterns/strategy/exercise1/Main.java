package com.baldev.patterns.strategy.exercise1;

public class Main{

    public static void main(String[] args) {

        PriceCalculator priceCalculator = new PriceCalculator();
        priceCalculator.setDiscountStrategy(new PremiumCustomerDiscount());
        System.out.println(priceCalculator.calculate(1000));
    }
}
