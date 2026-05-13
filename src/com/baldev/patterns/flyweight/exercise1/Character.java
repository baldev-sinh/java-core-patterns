package com.baldev.patterns.flyweight.exercise1;

public class Character {
    private final char value;
    private final int row;
    private final int col;
    private final CharacterStyle style;

    public Character(char value, int row, int col, CharacterStyle style) {
        this.value = value;
        this.row = row;
        this.col = col;
        this.style = style;
    }

    public void draw(){
        style.display(value, row, col);
    }
}
