package com.baldev.patterns.adapter.exercise2;

public class StripeAdapter implements PaymentProcessor{
    private final StripeGateway stripeGateway = new StripeGateway();

    @Override
    public void pay(double amount) {
        stripeGateway.charge(amount);
    }
}
