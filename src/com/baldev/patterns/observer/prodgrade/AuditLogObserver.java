package com.baldev.patterns.observer.prodgrade;

public class AuditLogObserver implements OrderObserver{

    @Override
    public void onOrderUpdated(OrderEvent event) {
        System.out.println("Writing audit log: " + event);
    }
}
