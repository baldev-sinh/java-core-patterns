package com.baldev.patterns.flyweight.exercise1;

import java.util.HashMap;
import java.util.Map;

public class CharacterStyleFactory {

    private final static Map<String, CharacterStyle> styles = new HashMap<>();

    public static CharacterStyle getStyle(String font, int size, String color) {
        String key = font + "-" + size + "-" + color;

        if (!styles.containsKey(key)) {
            CharacterStyle style = new CharacterStyle(font, size, color);
            styles.put(key, style);
            System.out.println("New style crated with font: " + font + " size: " + size + " color: " + color);
        }
        return styles.get(key);
    }
}
