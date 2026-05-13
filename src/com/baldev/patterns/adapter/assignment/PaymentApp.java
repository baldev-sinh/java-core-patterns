package com.baldev.patterns.adapter.assignment;

public class PaymentApp {

    public void makePayment(int rupees){
        PaymentAdapter adapter = new PaymentAdapter();
        adapter.payViaRupee(rupees);
    }

    public static void main(String[] args) {
        PaymentApp app = new PaymentApp();
        app.makePayment(2000);
    }
}
