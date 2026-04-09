package org.designPattern.Creational.Singleton;

public class SingletonDemo {
    static void main(String[] args) {
        // creating the lazy Initialization object
        LazySingleton obj = LazySingleton.getSingletonObj();
        System.out.println("object 1  : "+obj.hashCode());
        LazySingleton obj2= LazySingleton.getSingletonObj();
        System.out.println("object 2 : "+obj2.hashCode());

        // creating the Eager Initialization object

        EagerSingleton object1=EagerSingleton.getInstance();
        System.out.println("object 1 hashcode:"+object1.hashCode());
        EagerSingleton object2=EagerSingleton.getInstance();
        System.out.println("object 2 hashcode:" +object2.hashCode());


        // creating the Double-Checked Locking object
        DoubleCheckLockingSingleton object3=DoubleCheckLockingSingleton.getInstance();
        System.out.println(object3.hashCode());
        DoubleCheckLockingSingleton object4=DoubleCheckLockingSingleton.getInstance();
        System.out.println(object4.hashCode());

        // creating the Bill Pugh Singleton object
        BillPughSingleton object5=BillPughSingleton.getInstance();
        System.out.println(object5.hashCode());
        BillPughSingleton object6=BillPughSingleton.getInstance();
        System.out.println(object6.hashCode());

        // creating the Thread safe singleton object
        ThreadSafeSingleton obj7= ThreadSafeSingleton.getInstance();
        System.out.println(obj7.hashCode());
        ThreadSafeSingleton obj8= ThreadSafeSingleton.getInstance();
        System.out.println(obj8.hashCode());
    }
}
