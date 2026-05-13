package com.baldev.patterns.strategy.exercise2;

public class DatabaseLogger implements LoggerStrategy{
    @Override
    public void log(String message) {
        System.out.println("Written to Database: " + message);
    }
}
