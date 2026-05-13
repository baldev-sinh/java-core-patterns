package com.baldev.patterns.templatemethod.practice;

public class GiftOrder extends OrderProcess{
    @Override
    protected void makePayment() {
        System.out.println("Online payment done");
    }

    @Override
    protected void deliver() {
        System.out.println("Order delivered with Online payment");
    }

    @Override
    protected void sendConfirmation(){
        System.out.println("Order confirmation sent for Gift product");
    }
}
