package org.designPattern.Creational.Singleton;

public class DoubleCheckLockingSingleton {

    /*
    *       Double-Checked Locking
    *              Pros: Fast + Thread-safe
    *              Most commonly used in real-world apps
    *
    * */
    private static volatile DoubleCheckLockingSingleton instance;

    private DoubleCheckLockingSingleton() {
    }

    public static DoubleCheckLockingSingleton getInstance() {
        if (instance == null) {
            synchronized (DoubleCheckLockingSingleton.class) {
                if (instance == null) {
                    instance = new DoubleCheckLockingSingleton();
                }
            }
        }
        return instance;
    }
}
