package org.designPattern.Creational.Singleton;

import java.io.Serializable;

public class LazySingleton implements Serializable {

    /*
         Lazy Initialization
            Pros: Created only when needed
            Cons: Not safe in multithreading
     */

    private static LazySingleton instance;

    private LazySingleton(){
//        if (instance==null){
//            throw new RuntimeException("you are trying to break singleton");
//        }

    }

    public static LazySingleton getSingletonObj(){
        if (instance==null){
            instance = new LazySingleton();
        }
        return instance;
    }
}
