package com.baldev.patterns.observer.excercise;

public class PhoneDisplay implements Observer{

    @Override
    public void update(float temperature, float humidity, float pressure) {
        System.out.println("Phone Display -> Temp: " + temperature +
                ", Humidity: " + humidity +
                ", Pressure: " + pressure);
    }
}
