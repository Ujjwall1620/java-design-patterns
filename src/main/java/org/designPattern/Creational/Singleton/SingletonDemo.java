package org.designPattern.Creational.Singleton;

import java.io.*;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class SingletonDemo {
    static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException, IOException, ClassNotFoundException {
        // creating the lazy Initialization object
        System.out.println("lazy Initialization");
        LazySingleton obj = LazySingleton.getSingletonObj();
        System.out.println("object 1  : "+obj.hashCode());
        LazySingleton obj2= LazySingleton.getSingletonObj();
        System.out.println("object 2 : "+obj2.hashCode());

        // creating the Eager Initialization object
        System.out.println("Eager Initialization");
        EagerSingleton object1=EagerSingleton.getInstance();
        System.out.println("object 1 hashcode:"+object1.hashCode());
        EagerSingleton object2=EagerSingleton.getInstance();
        System.out.println("object 2 hashcode:" +object2.hashCode());


        // creating the Double-Checked Locking object

        System.out.println("Double-Checked Locking");
        DoubleCheckLockingSingleton object3=DoubleCheckLockingSingleton.getInstance();
        System.out.println("object 1 hashcode:"+object3.hashCode());
        DoubleCheckLockingSingleton object4=DoubleCheckLockingSingleton.getInstance();
        System.out.println("object 2 hashcode:"+object4.hashCode());

        // creating the Bill Pugh Singleton object
        System.out.println("Bill Pugh Singleton object");
        BillPughSingleton object5=BillPughSingleton.getInstance();
        System.out.println("object 1 hashcode:"+object5.hashCode());
        BillPughSingleton object6=BillPughSingleton.getInstance();
        System.out.println("object 2 hashcode:"+object6.hashCode());

        // creating the Thread safe singleton object
        System.out.println("Thread safe singleton object");
        ThreadSafeSingleton obj7= ThreadSafeSingleton.getInstance();
        System.out.println("object 1 hashcode:"+obj7.hashCode());
        ThreadSafeSingleton obj8= ThreadSafeSingleton.getInstance();
        System.out.println("object 2 hashcode:"+obj8.hashCode());


        /*
        *    // ways of break singleton
        *
        *    1) Reflection API to break singleton pattern
        *       sol: to prevent singleton by Reflection
        *       1-> if object is already created then throw exception in constructor
        *
        *     2) serialization and deserialization to break singleton pattern
        *       sol
        *
        * */



        // Reflection api to break singleton
        System.out.println("breaking singleton using Reflection API");
        LazySingleton object9= LazySingleton.getSingletonObj();
        System.out.println(object9);
        Constructor<LazySingleton> constructor= LazySingleton.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        LazySingleton object10=constructor.newInstance();
        System.out.println(object10);


        // serialization to break singleton
        LazySingleton object11 = LazySingleton.getSingletonObj();

        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("abc.ob"));
        oos.writeObject(object11);  //orrect
        oos.close();

        System.out.println("serialization done!!");

        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("abc.ob"));
        LazySingleton object12 = (LazySingleton) ois.readObject();  // ✅ correct
        ois.close();

        System.out.println("object 1 hashcode: " + object11.hashCode());
        System.out.println("object 2 hashcode: " + object12.hashCode());

    }
}
