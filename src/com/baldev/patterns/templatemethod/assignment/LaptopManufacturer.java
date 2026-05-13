package com.baldev.patterns.templatemethod.assignment;

public class LaptopManufacturer extends ComputerManufacturer{
    @Override
    public void addHardDisk() {
        System.out.println("Laptop HardDisk added");
    }

    @Override
    public void addRAM() {
        System.out.println("Laptop RAM added");
    }

    @Override
    public void addKeyboard() {
        System.out.println("Laptop Keyboard added");
    }
}
