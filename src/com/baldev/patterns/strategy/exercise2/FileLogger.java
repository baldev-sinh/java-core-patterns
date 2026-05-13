package com.baldev.patterns.strategy.exercise2;

public class FileLogger implements LoggerStrategy{
    @Override
    public void log(String message) {
        System.out.println("Written to File: "+message);
    }
}
