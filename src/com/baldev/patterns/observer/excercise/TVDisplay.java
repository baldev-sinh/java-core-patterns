package com.baldev.patterns.observer.excercise;

public class TVDisplay implements Observer{

    @Override
    public void update(float temperature, float humidity, float pressure) {
        System.out.println("TV Display -> Temp: " + temperature +
                ", Humidity: " + humidity +
                ", Pressure: " + pressure);
    }
}
