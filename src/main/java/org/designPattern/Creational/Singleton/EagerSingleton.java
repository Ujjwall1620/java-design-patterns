package org.designPattern.Creational.Singleton;

public class EagerSingleton {
/*
           Eager Initialization
                Pros: Simple, thread-safe
                Cons: Instance created even if not used

*/
        private static final EagerSingleton instance = new EagerSingleton();

        private EagerSingleton(){}

        public static EagerSingleton getInstance() {
            return instance;
        }
    }

