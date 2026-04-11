package org.designPattern.Creational.FactoryPattern;

public class rectangle implements shapes{

    @Override
    public double area() {
        System.out.println("Drawing rectangle!");
        return 435.43;
    }
}
