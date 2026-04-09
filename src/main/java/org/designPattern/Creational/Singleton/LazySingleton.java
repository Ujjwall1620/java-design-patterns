package org.designPattern.Creational.Singleton;

public class LazySingleton {

    /*
         Lazy Initialization
            Pros: Created only when needed
            Cons: Not safe in multithreading
     */

    private static LazySingleton instance;

    private LazySingleton(){}

    public static LazySingleton getSingletonObj(){
        if (instance==null){
            instance = new LazySingleton();
        }
        return instance;
    }
}
