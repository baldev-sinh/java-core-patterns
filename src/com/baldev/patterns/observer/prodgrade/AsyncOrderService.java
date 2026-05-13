package com.baldev.patterns.observer.prodgrade;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AsyncOrderService {
    private final List<OrderObserver> observers = new CopyOnWriteArrayList<>();

    private final ExecutorService executorService = Executors.newFixedThreadPool(5);

    public void registerObserver(OrderObserver observer){
        Objects.requireNonNull(observer, "observer cannot be null");
        observers.add(observer);
    }

    public void removeObserver(OrderObserver observer){
        observers.remove(observer);
    }

    public void updateOrderStatus(String orderId, String status){
        OrderEvent event = new OrderEvent(orderId, status);

        for(OrderObserver observer : observers){
            executorService.submit(() -> {
                        try{
                            observer.onOrderUpdated(event);
                        }catch (Exception e){
                            System.out.println("Observer failed: " + e.getMessage());
                        }
                    });
        }
    }


}
