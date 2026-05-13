package com.baldev.patterns.templatemethod.assignment;

public class Test {
    public static void main(String[] args) {
        ComputerManufacturer manufacturer = new LaptopManufacturer();
        manufacturer.buildComputer();
    }
}
