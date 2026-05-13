package com.baldev.patterns.observer.prodgrade;

public interface OrderObserver {
    void onOrderUpdated(OrderEvent event);
}
