package com.baldev.patterns.strategy.excercise3;

public class Test {
    public static void main(String[] args) {

        PaymentContext context = new PaymentContext();
        context.setStrategy(new CreditCardPayment());
        context.executePayment(100.0);

        context.setStrategy(new UpiPayment());
        context.executePayment(200);
    }
}
