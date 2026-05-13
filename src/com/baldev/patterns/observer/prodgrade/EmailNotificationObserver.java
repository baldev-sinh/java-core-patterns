package com.baldev.patterns.observer.prodgrade;

public class EmailNotificationObserver implements OrderObserver{

    @Override
    public void onOrderUpdated(OrderEvent event) {
        System.out.println("Sending EMAIL for order: " + event);
    }
}
