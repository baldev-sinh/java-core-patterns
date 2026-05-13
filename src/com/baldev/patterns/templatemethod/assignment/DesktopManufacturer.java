package com.baldev.patterns.templatemethod.assignment;

public class DesktopManufacturer extends ComputerManufacturer{
    @Override
    public void addHardDisk() {
        System.out.println("Desktop HardDisk added");
    }

    @Override
    public void addRAM() {
        System.out.println("Desktop RAM added");
    }

    @Override
    public void addKeyboard() {
        System.out.println("Desktop Keyboard added");
    }
}
