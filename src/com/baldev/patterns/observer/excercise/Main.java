package com.baldev.patterns.observer.excercise;

public class Main {

    public static void main(String[] args) {

        WeatherStation station = new WeatherStation();

        Observer phoneDisplay = new PhoneDisplay();
        Observer tvDisplay = new TVDisplay();

        station.registerObserver(phoneDisplay);
        station.registerObserver(tvDisplay);

        station.setMeasurements(12.3f, 32.3f, 288.3f);

        station.removeObserver(tvDisplay);

        station.setMeasurements(77.4f, 23.4f, 211f);
    }
}
