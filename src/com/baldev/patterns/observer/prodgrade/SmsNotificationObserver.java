package com.baldev.patterns.observer.prodgrade;

public class SmsNotificationObserver implements OrderObserver{

    @Override
    public void onOrderUpdated(OrderEvent event) {
        System.out.println("Sending SMS for order: " + event);
    }
}
