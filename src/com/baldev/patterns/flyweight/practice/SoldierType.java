package com.baldev.patterns.flyweight.practice;

public class SoldierType {
    private final String weapon;
    private final String color;

    public SoldierType(String weapon, String color){
        this.weapon = weapon;
        this.color = color;
    }

    public void display(int x, int y) {
        System.out.println(
                "Weapon: " + weapon +
                        ", Color: " + color +
                        ", Position: (" + x + ", " + y + ")"
        );
    }

}
