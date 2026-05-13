package com.baldev.patterns.strategy.exercise2;

public class Main {
    public static void main(String[] args) {

        ApplicationLogger logger = new ApplicationLogger(new DatabaseLogger());
        logger.log("Baldev");
    }
}
