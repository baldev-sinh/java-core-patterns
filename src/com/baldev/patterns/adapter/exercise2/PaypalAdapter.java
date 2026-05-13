package com.baldev.patterns.adapter.exercise2;

public class PaypalAdapter implements PaymentProcessor{
    private final PaypalGateway paypalGateway = new PaypalGateway();

    @Override
    public void pay(double amount) {
        paypalGateway.makePayment(amount);
    }
}
