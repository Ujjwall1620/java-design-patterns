package org.designPattern.Creational.Singleton;

public class ThreadSafeSingleton {

    /*
    *       Thread-Safe (Synchronized Method)
    *              Pros: Thread-safe
    *              Cons: Slower due to synchronization
    *
    * */
    private static ThreadSafeSingleton instance;

    private ThreadSafeSingleton() {}

    public static synchronized ThreadSafeSingleton getInstance() {
        if (instance == null) {
            instance = new ThreadSafeSingleton();
        }
        return instance;
    }
}
