package com.baldev.patterns.flyweight;

import java.util.HashMap;
import java.util.Map;

public class ShapeFactory {

    private static final Map<String, Shape> shapes = new HashMap<>();

    public static Shape getShape(String type) {
        Shape shape = null;
        if (shapes.get(type) != null) {
            shape = shapes.get(type);
        } else {
            shape =
                    switch (type) {
                        case "circle" -> new Circle();
                        case "rectangle" -> new Rectangle();
                        default -> null;
                    };
            shapes.put(type, shape);
        }
        return shape;
    }
}
