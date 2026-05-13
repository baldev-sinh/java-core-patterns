package com.baldev.patterns.flyweight.practice;



public class Soldier {
    private int x;
    private int y;
    private SoldierType soldierType;

    public Soldier(int x, int y, SoldierType soldierType){
        this.x = x;
        this.y = y;
        this.soldierType = soldierType;
    }

    public void display(){
        soldierType.display(x, y);
    }


}
