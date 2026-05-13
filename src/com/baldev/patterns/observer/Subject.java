package com.baldev.patterns.observer;

public interface Subject {
    void register(Observer observer);
    void remove(Observer observer);
    void notfiyObservers();
}
