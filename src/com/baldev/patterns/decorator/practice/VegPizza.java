package com.baldev.patterns.decorator.practice;


public class VegPizza implements Pizza {


    @Override
    public String getDescription() {
        return "Veg Pizza";
    }

    @Override
    public double getCost() {
        return 100;
    }
}
