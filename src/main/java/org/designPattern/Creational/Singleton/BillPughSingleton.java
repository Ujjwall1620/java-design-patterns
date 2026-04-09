package org.designPattern.Creational.Singleton;

public class BillPughSingleton {

    /*
    *           Bill Pugh Singleton
    *            Pros:
    *               Thread-safe
    *               Lazy loading
    *               No synchronization overhead
    *               Best choice for most cases
    **/

    private BillPughSingleton() {}

    private static class Holder {
        private static final BillPughSingleton INSTANCE = new BillPughSingleton();
    }

    public static BillPughSingleton getInstance() {
        return Holder.INSTANCE;
    }
}
