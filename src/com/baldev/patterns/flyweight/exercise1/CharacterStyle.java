package com.baldev.patterns.flyweight.exercise1;

public class CharacterStyle {
    private final String font;
    private final int size;
    private final String color;

    public CharacterStyle(String font, int size, String color) {
        this.font = font;
        this.size = size;
        this.color = color;
    }

    public void display(char c, int row, int col) {
        System.out.println(
                "Character: " + c +
                        ", Font: " + font +
                        ", Size: " + size +
                        ", Color: " + color +
                        ", Position: (" + row + ", " + col + ")"
        );
    }
}
