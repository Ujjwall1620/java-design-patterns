package org.designPattern.Creational.FactoryPattern;

public class triangle implements shapes{
    @Override
    public double area() {
        System.out.println("Drawing triangle!");
        return 342.43;
    }
}
