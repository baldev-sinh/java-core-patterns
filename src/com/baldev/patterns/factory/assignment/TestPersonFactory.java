package com.baldev.patterns.factory.assignment;

public class TestPersonFactory {
    public static void main(String[] args) {
        PersonStore personStore = new PersonStore();
        personStore.getPerson("male");
    }
}
