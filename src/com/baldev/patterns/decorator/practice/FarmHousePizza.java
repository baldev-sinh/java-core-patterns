package com.baldev.patterns.decorator.practice;

public class FarmHousePizza implements Pizza {


    @Override
    public String getDescription() {
        return "FarmHouse Pizza";
    }

    @Override
    public double getCost() {
        return 200;
    }
}
