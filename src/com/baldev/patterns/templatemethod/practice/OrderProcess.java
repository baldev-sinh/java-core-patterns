package com.baldev.patterns.templatemethod.practice;

public abstract class OrderProcess {
    final void placeOrder(){
        selectOrder();
        makePayment();
        deliver();
        sendConfirmation();
    }

    private void selectOrder(){
        System.out.println("Order selected");
    }

    protected abstract void makePayment();
    protected abstract void deliver();

    protected void sendConfirmation(){
        System.out.println("Order confirmation send");
    }
}
