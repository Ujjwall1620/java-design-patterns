package org.designPattern.Creational.FactoryPattern;

import java.awt.*;

public class ShapeFactory {

    public shapes getShape(String type) {
        if (type == null) return null;

        if (type.trim().equalsIgnoreCase("CIRCLE")) {
            return new Circle();
        } else if (type.trim().equalsIgnoreCase("RECTANGLE")) {
            return new rectangle();
        } else if (type.trim().equalsIgnoreCase("TRIANGLE")) {
            return new triangle();
        }
        return null;
    }
}
