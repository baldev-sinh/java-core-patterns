package com.baldev.patterns.strategy.exercise2;

public class ConsoleLogger implements LoggerStrategy{
    @Override
    public void log(String message) {
        System.out.println("Written to console: " + message);
    }
}
