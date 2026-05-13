package com.baldev.patterns.proxy;

import java.util.List;

public interface Customer {
    int getId();
    List<Order> getOrders();
}
