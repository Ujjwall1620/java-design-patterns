package org.designPattern.Creational.FactoryPattern;

public class FactoryDemo {
    public static void main(String[] args) {

        ShapeFactory factory = new ShapeFactory();

        shapes shape1 = factory.getShape("CIRCLE");
        shape1.area();

        shapes shape2 = factory.getShape("RECTANGLE");
        shape2.area();

        shapes shape3 = factory.getShape("triangle");
        shape3.area();
    }
}

