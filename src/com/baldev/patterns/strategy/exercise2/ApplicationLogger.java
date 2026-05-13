package com.baldev.patterns.strategy.exercise2;

public class ApplicationLogger {
    private final LoggerStrategy loggerStrategy;

    public ApplicationLogger(LoggerStrategy loggerStrategy) {
        this.loggerStrategy = loggerStrategy;
    }

    public void log(String message) {
        loggerStrategy.log(message);
    }
}
