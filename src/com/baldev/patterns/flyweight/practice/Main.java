package com.baldev.patterns.flyweight.practice;

public class Main {
    public static void main(String[] args) {

        SoldierType sniper1 = SoldierFactory.get("sniper", "Black");
        SoldierType sniper2 = SoldierFactory.get("sniper", "Black");
        SoldierType sniper3 = SoldierFactory.get("sniper", "Black");
        SoldierType ak47 = SoldierFactory.get("ak47", "Black");

        System.out.println(SoldierFactory.soldierTypes.size());
    }
}
