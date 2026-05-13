package com.baldev.patterns.templatemethod.practice;

public class Main {
    public static void main(String[] args) {
        OrderProcess order = new GiftOrder();
        order.placeOrder();
    }
}
