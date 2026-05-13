package com.baldev.patterns.strategy;

// It is similar to Factory pattern
// The difference is
// Factory: Creates object
// Strategy: Uses object behaviour
// Often they are used together
//PaymentStrategy strategy = PaymentFactory.get(type);
//cart.setPaymentStrategy(strategy);

public class Main {
    public static void main(String[] args) {

        ShoppingCart cart = new ShoppingCart();
        cart.setPaymentStrategy(new CardPayment("123456"));
        cart.checkout(100);
    }
}
