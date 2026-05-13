package com.baldev.patterns.observer.prodgrade;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

public class OrderService {
    private final List<OrderObserver> observers = new CopyOnWriteArrayList<>();

    public void registerObserver(OrderObserver observer){
        Objects.requireNonNull(observer, "observer cannot be null");
        observers.add(observer);
    }

    public void removeObserver(OrderObserver observer){
        observers.remove(observer);
    }

    public void updateOrderStatus(String orderId, String status){
        OrderEvent event = new OrderEvent(orderId, status);
        notifyObservers(event);
    }

    private void notifyObservers(OrderEvent event){
        for(OrderObserver observer : observers){
            try {
                observer.onOrderUpdated(event);
            }catch (Exception ex){
                System.err.println(
                        "Observer failed: " + observer.getClass().getSimpleName() +
                                ", error=" + ex.getMessage());
            }
        }
    }
}
