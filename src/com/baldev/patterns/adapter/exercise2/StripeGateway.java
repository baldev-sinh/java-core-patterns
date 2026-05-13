package com.baldev.patterns.adapter.exercise2;

public class StripeGateway {
    public void charge(double amount){
        System.out.println("Paid using Stripe: " + amount);
    }
}
