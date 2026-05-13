package com.baldev.patterns.observer.prodgrade;

import java.time.Instant;

public class OrderEvent {

    private final String orderId;
    private final String status;
    private Instant timestamp;

    public OrderEvent(String orderId, String status){
        this.orderId = orderId;
        this.status = status;
        this.timestamp = Instant.now();
    }

    public String getOrderId() {
        return orderId;
    }

    public String getStatus() {
        return status;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "OrderEvent{" +
                "orderId='" + orderId + '\'' +
                ", status='" + status + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}
