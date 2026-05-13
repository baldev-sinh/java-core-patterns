package com.baldev.patterns.adapter.exercise2;

public class Main {

    public static void main(String[] args) {

        PaymentProcessor processor1 = new PaypalAdapter();
        processor1.pay(500);

        PaymentProcessor processor2 = new StripeAdapter();
        processor2.pay(1000);
    }
}
