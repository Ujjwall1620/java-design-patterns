# 🏭 Factory Design Pattern (Java)

## 📌 Overview

The Factory Design Pattern is a **Creational Design Pattern** that provides an interface for creating objects without exposing the exact instantiation logic.
Instead of using the `new` keyword directly, a **factory class** is responsible for object creation.

---

## 🎯 Problem It Solves

In traditional code:

* Object creation is scattered ❌
* Code becomes tightly coupled ❌
* Adding new types requires modifying existing code ❌

👉 The Factory Pattern solves this by:

* Centralizing object creation
* Promoting loose coupling
* Making the system easily extensible

---

## ⚙️ How It Works

1. Define a **common interface**
2. Implement multiple classes (Circle, Rectangle, Triangle)
3. Use a **Factory class** to return the correct object based on input

---

## 🧱 Structure

```text id="j4g6xp"
Shape (Interface)
   ▲
   │
 ┌───────────────┐
 │      │        │
Circle Rectangle Triangle

        ↓
   ShapeFactory
```

---

## 💻 Implementation

### 🔹 1. Interface

```java id="7g2s8k"
public interface shapes{
    double area();
}
```

---

### 🔹 2. Concrete Classes

```java id="c0j4x9"
public class Circle implements shapes {
    @Override
    public double area() {
        System.out.println("Drawing Circle");
        return 243.34;
    }
}

```

```java id="p8v2k1"
public class rectangle implements shapes{
    @Override
    public double area() {
        System.out.println("Drawing rectangle!");
        return 435.43;
    }
}
```

```java id="x5n3q7"
public class triangle implements shapes{
    @Override
    public double area() {
        System.out.println("Drawing triangle!");
        return 342.43;
    }
}

```

---

### 🔹 3. Factory Class (Core Logic 🔥)

```java id="u3r7m2"
public class ShapeFactory {

    public shapes getShape(String type) {
        if (type == null) return null;

        if (type.trim().equalsIgnoreCase("CIRCLE")) {
            return new Circle();
        } else if (type.trim().equalsIgnoreCase("RECTANGLE")) {
            return new rectangle();
        } else if (type.trim().equalsIgnoreCase("TRIANGLE")) {
            return new triangle();
        }
        return null;
    }
}
```

---

### 🔹 4. Usage (Demo)

```java id="f1k9z6"
public class FactoryDemo {
    public static void main(String[] args) {

        ShapeFactory factory = new ShapeFactory();

        Shape shape1 = factory.getShape("CIRCLE");
        shape1.area();

        Shape shape2 = factory.getShape("RECTANGLE");
        shape2.area();

        Shape shape3 = factory.getShape("TRIANGLE");
        shape3.area();
    }
}
```

---

## 🧠 Real-World Example

In a **Restaurant Management System**:

* A factory can create different types of orders:

    * Dine-In Order
    * Takeaway Order
    * Online Order

👉 Benefits:

* Clean code structure
* Easy to extend
* Reduced coupling

---

## ✅ Advantages

* Promotes **loose coupling**
* Centralized object creation
* Easy to extend (Open/Closed Principle)
* Improves maintainability

---

## ❌ Disadvantages

* More classes required
* Can be over-engineered for small projects

---

## 🏁 Conclusion

The Factory Design Pattern is useful when:

* You need to create multiple related objects
* Object creation logic should be hidden
* You want scalable and maintainable code

---

## 🚀 Next Steps

Explore:

* Builder Pattern
* Abstract Factory Pattern
* Strategy Pattern

---

💡 *Tip: Try adding new shapes (like Square, Pentagon) without modifying existing logic to fully understand the power of this pattern.*
