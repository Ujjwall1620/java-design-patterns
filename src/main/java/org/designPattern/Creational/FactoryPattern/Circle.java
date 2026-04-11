package org.designPattern.Creational.FactoryPattern;

public class Circle implements shapes {
    @Override
    public double area() {
        System.out.println("Drawing Circle");
        return 243.34;
    }
}
