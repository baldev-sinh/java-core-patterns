package com.baldev.patterns.flyweight.practice;

import java.util.HashMap;
import java.util.Map;

public class SoldierFactory {
    static Map<String, SoldierType> soldierTypes = new HashMap<>();

    public static SoldierType get(String weapon, String color) {
        String key = weapon + "_" + color;

        if (!soldierTypes.containsKey(key)) {
            soldierTypes.put(key, new SoldierType(weapon, color));
        }

        return soldierTypes.get(key);

    }
}
