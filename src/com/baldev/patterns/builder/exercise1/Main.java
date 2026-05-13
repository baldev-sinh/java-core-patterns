package com.baldev.patterns.builder.exercise1;

public class Main  {
    public static void main(String[] args) {

        Laptop laptop = new Laptop.Builder("Dell", "16")
                .processor("i7")
                .storage("512")
                .graphicsCard("Intel")
                .touchScreen("Yes")
                .build();

        System.out.println(laptop);
    }
}
