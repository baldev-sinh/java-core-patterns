package com.baldev.patterns.templatemethod.practice;

public class CODOrder extends OrderProcess{
    @Override
    protected void makePayment() {
        System.out.println("COD payment done");
    }

    @Override
    protected void deliver() {
        System.out.println("Order delivered with COD payment");
    }
}
