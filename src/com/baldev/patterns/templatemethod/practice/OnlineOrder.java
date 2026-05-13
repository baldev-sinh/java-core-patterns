package com.baldev.patterns.templatemethod.practice;

public class OnlineOrder extends OrderProcess{
    @Override
    protected void makePayment() {
        System.out.println("Online payment done");
    }

    @Override
    protected void deliver() {
        System.out.println("Order delivered with Online payment");
    }
}
