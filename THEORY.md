## The concept of an interface, declaration syntax.

### 1. What is an interface?

If an abstract class is a blueprint of a house, then an interface is more like a contract or agreement to perform certain tasks. For example, if you call a plumber, you expect them to be able to "fix the faucet" and "fix the leak." How they do it doesn't matter, as long as it gets done right. In Java, an interface is just such a contract: it specifies which methods must be implemented, but doesn't specify *how*.

**Brief and to the point:**

**An interface** is a special type in Java that defines a set of methods that classes that subscribe to the interface must implement.

- An interface only describes "**what to do**," not "**how to do**."
- Before Java 8, interfaces did not contain method implementations.
- An interface is a pure contract: if a class implements an interface, it must implement all of its methods.

**Why is this convenient?**

- You can "attach" multiple interfaces to a class—that is, give it multiple "roles."
- This allows you to build flexible and extensible architectures where classes can implement different capabilities.
- Interfaces are widely used in the Java standard library (e.g., Comparable, Serializable, Runnable, etc.).

### 2. Interface Declaration Syntax

Declaring an interface in Java is very simple. The **interface** keyword is used for this. Before Java 8, interface methods were considered **public abstract** by default, even if not explicitly stated. This means the method must be implemented in the class that implements the interface.

#### Interface Example

```java
public interface Movable {
    void move(int x, int y);
}
```

- Here we declared the **Movable** interface (can be translated as "movable" or "able to move").
- Inside, the **move(int x, int y)** method is declared. There is no method body—only a signature. This is the "contract": "If you implement **Movable**, be kind enough to implement **move**."

#### Syntax Features

- Interface methods **have no body** (before Java 8).
- All interface methods are **public abstract** by default (they don't have to be explicitly declared).
- An interface can only contain constants (**public static final**), not regular fields.

**Example with a Constant**

```java
public interface Constants {
    int MAX_SPEED = 100; // public static final by default
}
```

### 3. The Difference Between an Interface and a Class

An interface is not a class! Let's figure out the difference.

| **Class (including abstract)** | **Interface** |
| --- | --- |
| Can contain fields (state) | Cannot contain fields (only constants) |
| Can contain method implementations | Before Java 8, interfaces couldn't contain implementations, only signatures |
| Can be created with **new** (if not abstract) | Cannot be created directly |
| Only one inheritance (**extends**) | A class can implement multiple interfaces (**implements**) |
| Used for "what it is" | Used for "what it can do" |

**The class implements the interface using** **implements**

```java
public class Robot implements Movable {
    @Override
    public void move(int x, int y) {
        System.out.println("The robot moves to the point (" + x + ", " + y + ")");
    }
}
```

- The **Robot** class implements the **Movable** interface.
- The **implements** keyword means "implements."
- You must implement all interface methods (otherwise, you will get a compilation error).
- Don't forget the **@Override** annotation—it's optional, but it helps the compiler and you avoid errors.

### 4. Interface Usage Example

Let's write a simple example to see how this works in real life. Imagine we have a **Movable** interface, and we want different classes to be able to "move": a robot, a car, an animal...

#### Step 1. Declare the Interface

```java
public interface Movable {
    void move(int x, int y);
}
```

#### Step 2. Implement the Interface in a Class

```java
public class Robot implements Movable {
    @Override
    public void move(int x, int y) {
        System.out.println("The robot moves to point (" + x + ", " + y + ")");
    }
}
```

#### Step 3. Using the Interface

```java
public class Main {
    public static void main(String[] args) {
        Movable m = new Robot(); // Interface type variable!
        m.move(10, 20); // Outputs: Robot moves to point (10, 20)
    }
}
```

**Note**

- We can declare a variable of interface type (**Movable m**) and assign it an object of a class that implements this interface (**new Robot()**).
- This allows us to write generic code that works with any "movable" object without knowing what class it actually is.

**Compile error if you don't implement the method**

```
Error: Class 'Robot' must either be declared abstract or implement abstract method 'move(int, int)' in 'Movable'
```

This is the power of an interface—it **guarantees** that all implementing classes will have the required methods.

### 5. Interfaces in the Java Standard Library

Interfaces aren't just a "school" topic. They are used extensively throughout the Java Standard Library. Here are a few examples:

- **Comparable<T>** is an interface for comparing objects (for example, when sorting).
- **Runnable** is an interface for starting a thread.
- **Serializable** is a marker interface indicating that an object can be serialized.
- **List, Set, Map** are collection interfaces.

#### Example: Comparable

```java
public class Person implements Comparable<Person> {
    String name;
    int age;
    
    // Constructor and other methods...
    
    @Override
    public int compareTo(Person other) {
        return this.age - other.age;
    }
}
```

Now **Person** objects can be sorted because they implement the **Comparable** interface.

### 6. Visual diagram: how the interface works

```
+-------------------+         +-------------------+
| interface         |         | class             |
| Movable           |<--------| Robot             |
|-------------------|         |-------------------|
| +move(int, int)   |         | +move(int, int)   |
+-------------------+         +-------------------+
```

- The arrow shows that the **Robot** class implements the **Movable** interface.
- An interface only defines "what should be," while a class defines "how it works."

#### Real-Life Analogy

An interface in Java is like a driver's license. If you have a license (you implement the "Driver" interface), then you *know* how to drive a car. How exactly you do it is a matter of detail: some drive carefully, some drive quickly, but the main thing is that you've signed up to know how to do it.

### 7. Practical example: continuing our application

```java
public interface Movable {
    void move(int x, int y);
}

public class Animal implements Movable {
    protected String name;
    
    public Animal(String name) {
        this.name = name;
    }
    
    @Override
    public void move(int x, int y) {
        System.out.println(name + " moves to point (" + x + ", " + y + ")");
    }
}

public class Robot implements Movable {
    private String model;
    
    public Robot(String model) {
        this.model = model;
    }
    
    @Override
    public void move(int x, int y) {
        System.out.println("Robot " + model + " moves to coordinates (" + x + ", " + y + ")");
    }
}

public class Main {
    public static void main(String[] args) {
        Movable[] movables = {
            new Animal("Barsik"),
            new Robot("R2D2")
        };
        
        for (Movable m : movables) {
            m.move(5, 10);
        }
    }
}
```

**Result:**

```
Barsik moves to point (5, 10)
Robot R2D2 moves to coordinates (5, 10)
```

We've created an array of **Movable** objects. It can contain any objects that implement this interface! The code in the loop doesn't know whether it's an animal or a robot, but it knows that each can **move**.

### 8. Common Mistakes When Working with Interfaces

**Mistake №1: Trying to create an interface object directly.** An interface is a contract, not a concrete object. You can't write **new Movable()**—it will cause a compilation error. You must create objects of classes that implement the interface.

**Mistake №2: Not all interface methods are implemented.** If a class implements an interface but doesn't implement all of its methods, the compiler will generate an error: "Class must either be declared abstract or implement abstract method...". If you don't want to implement all the methods, declare the class as **abstract**.

**Mistake №3: Forgetting about access modifiers.** Interface methods are always **public** (even if not explicitly stated). Lowering the access level is not allowed in the implementing class, so the method must also be **public**.

**Mistake №4: Attempting to add regular fields to an interface.** Only constants (**public static final**) can be declared in an interface. Regular (non-static) fields cannot be added.
