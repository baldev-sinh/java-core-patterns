package com.baldev.patterns.observer.prodgrade;

public class Main {
    public static void main(String[] args) {

        OrderService orderService = new OrderService();

        orderService.registerObserver(new EmailNotificationObserver());
        orderService.registerObserver(new SmsNotificationObserver());
        orderService.registerObserver(new AuditLogObserver());

        orderService.updateOrderStatus("ORD-101", "CREATED");
        orderService.updateOrderStatus("ORD-101", "SHIPPED");

    }
}
