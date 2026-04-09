# 🔒 Singleton Design Pattern (Java)

## 📌 What is Singleton?

Singleton pattern ensure karta hai ki kisi class ka **sirf ek hi instance** bane aur usko globally access kiya ja sake.

---

## 🎯 When to Use?

* Database connection
* Logging service
* Configuration settings
* Cache management

---

## ⚙️ Key Features

* Private constructor
* Static instance
* Global access method

---

# 🧪 Singleton Implementations

---

## 1️⃣ Eager Initialization

### 💡 Concept:

Instance class load hote hi create ho jata hai.

### ✅ Pros:

* Thread-safe by default

### ❌ Cons:

* Memory waste ho sakti hai agar use na ho

```java
public class EagerSingleton {
    private static final EagerSingleton instance = new EagerSingleton();

    private EagerSingleton() {}

    public static EagerSingleton getInstance() {
        return instance;
    }
}
```

---

## 2️⃣ Lazy Initialization

### 💡 Concept:

Instance tab create hota hai jab first time call hoti hai

### ❌ Issue:

Thread-safe nahi hai

```java
public class LazySingleton {
    private static LazySingleton instance;

    private LazySingleton() {}

    public static LazySingleton getInstance() {
        if (instance == null) {
            instance = new LazySingleton();
        }
        return instance;
    }
}
```

---

## 3️⃣ Thread-Safe Singleton (Synchronized Method)

### 💡 Concept:

Method ko synchronized bana dete hain

### ❌ Cons:

Performance slow ho jata hai

```java
public class ThreadSafeSingleton {
    private static ThreadSafeSingleton instance;

    private ThreadSafeSingleton() {}

    public static synchronized ThreadSafeSingleton getInstance() {
        if (instance == null) {
            instance = new ThreadSafeSingleton();
        }
        return instance;
    }
}
```

---

## 4️⃣ Double-Checked Locking (Best Practice 🔥)

### 💡 Concept:

Synchronization sirf ek baar hota hai (efficient)

```java
public class DoubleCheckedSingleton {
    private static volatile DoubleCheckedSingleton instance;

    private DoubleCheckedSingleton() {}

    public static DoubleCheckedSingleton getInstance() {
        if (instance == null) {
            synchronized (DoubleCheckedSingleton.class) {
                if (instance == null) {
                    instance = new DoubleCheckedSingleton();
                }
            }
        }
        return instance;
    }
}
```

---

## 5️⃣ Bill Pugh Singleton (Recommended ⭐)

### 💡 Concept:

Inner static class use hoti hai

### ✅ Pros:

* Lazy loaded
* Thread-safe
* High performance

```java
public class BillPughSingleton {

    private BillPughSingleton() {}

    private static class Helper {
        private static final BillPughSingleton INSTANCE = new BillPughSingleton();
    }

    public static BillPughSingleton getInstance() {
        return Helper.INSTANCE;
    }
}
```

---

## 6️⃣ Enum Singleton (Best & Safest 🔥)

### 💡 Concept:

Java enum use karke singleton banate hain

### ✅ Pros:

* Thread-safe
* Serialization safe
* Reflection safe

```java
public enum EnumSingleton {
    INSTANCE;

    public void showMessage() {
        System.out.println("Singleton using Enum");
    }
}
```

---

# ⚠️ Common Issues in Singleton

### 🔸 Reflection Attack

Private constructor ko break kar sakta hai

### 🔸 Serialization Issue

Object dubara create ho sakta hai

### 🔸 Cloning Issue

Clone karke new instance ban sakta hai

---

# 🛡️ Solutions

* readResolve() method use karo (serialization fix)
* Enum singleton use karo (best solution)

---

# 🧠 Real-World Example

```java
public class DatabaseConnection {

    private static DatabaseConnection instance;

    private DatabaseConnection() {}

    public static DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }
}
```

---

# 🏁 Conclusion

| Method         | Thread Safe | Performance | Recommended |
| -------------- | ----------- | ----------- | ----------- |
| Eager          | ✅           | Medium      | ❌           |
| Lazy           | ❌           | High        | ❌           |
| Synchronized   | ✅           | Low         | ❌           |
| Double Checked | ✅           | High        | ✅           |
| Bill Pugh      | ✅           | High        | ⭐ Best      |
| Enum           | ✅           | High        | 🔥 Safest   |

---

# 🚀 Final Recommendation

👉 Interview + real projects ke liye:

* **Bill Pugh Singleton**
* **Enum Singleton**

---

💡 Tip: Apne project mein Singleton ko real use-case ke saath implement karo (jaise DB connection), sirf theory mat rakho.
