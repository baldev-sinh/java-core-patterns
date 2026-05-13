package com.baldev.patterns.facade;

public class OrderFacade {

    private final OrderProcessor orderProcessor = new OrderProcessor();

    public void processOrder(String name, int quantity){
        if(orderProcessor.checkStock(name)){
            String orderId = orderProcessor.placeOrder(name, quantity);
            orderProcessor.shipOrder(orderId);
        }
    }
}
