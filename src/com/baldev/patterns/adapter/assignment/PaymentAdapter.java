package com.baldev.patterns.adapter.assignment;

public class PaymentAdapter {
    public void payViaRupee(int rupees){
        double dollars = Math.round(rupees / 94.86);
        PaymentProcessor processor = new PaymentProcessoImpl();
        processor.pay(dollars);
    }
}
