package com.baldev.patterns.bridge;

public class Test {
    public static void main(String[] args) {

        ABCBank abcBank = new ABCBank();
        XYZBank xyzBank = new XYZBank();

        UPIPayment upiPayment = new UPIPayment(abcBank);
        upiPayment.makePayment("abc123", 1000);

        CardPayment cardPayment = new CardPayment(xyzBank);
        cardPayment.makePayment("xyz123", 2000);
    }
}
