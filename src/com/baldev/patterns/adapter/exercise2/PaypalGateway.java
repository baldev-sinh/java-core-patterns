package com.baldev.patterns.adapter.exercise2;

public class PaypalGateway {
    public void makePayment(double amount){
        System.out.println("Paid using Paypal: " + amount);
    }
}
