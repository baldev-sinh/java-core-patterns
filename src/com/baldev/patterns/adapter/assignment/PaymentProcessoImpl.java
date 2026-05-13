package com.baldev.patterns.adapter.assignment;

public class PaymentProcessoImpl implements PaymentProcessor {

    @Override
    public void pay(double dollars) {
        System.out.println("Payment done, paid amount: " + dollars + " USD");
    }
}
