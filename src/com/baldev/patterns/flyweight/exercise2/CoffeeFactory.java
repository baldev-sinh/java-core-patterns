package com.baldev.patterns.flyweight.exercise2;

import java.util.HashMap;
import java.util.Map;

public class CoffeeFactory {
    private final static Map<String, CoffeeType> coffeeTypes = new HashMap<>();

    public static CoffeeType getCoffeeType(String name, double price, int size){
        CoffeeType type = null;
        String key = name + "-" + price + "-" + size;
        if(!coffeeTypes.containsKey(key)){
            type = new CoffeeType(name, price, size);
            System.out.println("New Coffee type created. "+" name='" + name + '\'' +
                    ", price=" + price +
                    ", size=" + size);
            coffeeTypes.put(key, type);
        }
        return coffeeTypes.get(key);
    }
}
