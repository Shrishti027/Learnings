import java.util.ArrayList;
// - Abstraction = hiding implementation details and showing only essential features.
// - In Java, achieved using:
//      1) abstract classes
//      2) interfaces
// - An abstract class can have:
//      - abstract methods (no body) -> must be implemented by subclasses
//      - regular methods (with body) -> inherited as-is or overridden
// - You cannot create objects of an abstract class directly.
// - Use abstraction to:
//      - define a common "contract" for related classes
//      - reduce complexity by hiding internal logic
//
// TRICKS / INTERVIEW POINTS:
// - abstract methods cannot be:
//      - static
//      - private
//      - final
//   (because they must be overridden in subclasses)
// - A class with even one abstract method MUST be declared abstract.
// - You can have constructors in abstract classes (used by subclasses via super()).
// - Abstract class can have fields, regular methods, and abstract methods together.

abstract class Vehicle {
    // Regular field
    private String brand;

    // Constructor in abstract class (used by subclasses)
    public Vehicle(String brand) {
        this.brand = brand;
    }

    // Regular method with implementation (can be reused or overridden)
    public void startEngine() {
        System.out.println(brand + " engine is starting...");
    }

    // Abstract method: no body, only signature
    // Subclasses MUST implement this
    public abstract void drive();

    // Another abstract method
    public abstract int getSpeedLimit();
}

// ======================
// 2. INHERITANCE (using abstract class as base)
// ======================
// THEORY:
// - Inheritance = one class (subclass) inherits fields/methods from another (superclass).
// - In Java: use 'extends' for classes.
// - Promotes code reuse and hierarchical design.
// - Subclass can:
//      - override methods
//      - add new methods
//      - access non-private members of superclass
//
// TRICKS / INTERVIEW POINTS:
// - Java supports only **single inheritance** for classes (no class extends multiple classes).
// - To achieve multiple inheritance behavior, use **interfaces**.
// - 'super' keyword:
//      - calls superclass constructor
//      - accesses superclass methods/fields
// - Overridden methods must have:
//      - same name
//      - same parameters
//      - compatible return type
//      - not more restrictive access than superclass method

class Car extends Vehicle {
    private int topSpeed;

    public Car(String brand, int topSpeed) {
        // Calling superclass constructor
        super(brand);
        this.topSpeed = topSpeed;
    }

    // Implementing abstract method from Vehicle
    @Override
    public void drive() {
        System.out.println("Car is driving on roads. Top speed: " + topSpeed + " km/h");
    }

    // Implementing another abstract method
    @Override
    public int getSpeedLimit() {
        return topSpeed;
    }

    // New method specific to Car
    public void honk() {
        System.out.println("Car: Honk honk!");
    }
}

class Bike extends Vehicle {
    private boolean hasCarrier;

    public Bike(String brand, boolean hasCarrier) {
        super(brand);
        this.hasCarrier = hasCarrier;
    }

    @Override
    public void drive() {
        System.out.println("Bike is riding. Has carrier: " + hasCarrier);
    }

    @Override
    public int getSpeedLimit() {
        return 80; // example limit
    }

    public void applyBell() {
        System.out.println("Bike: Bell ring!");
    }
}

// ======================
// 3. ENCAPSULATION
// ======================
// THEORY:
// - Encapsulation = wrapping data (fields) and methods together, and restricting direct access.
// - Achieved using:
//      - private fields
//      - public getters/setters (or other controlled methods)
// - Benefits:
//      - data security
//      - validation before changing data
//      - easier to maintain and change internal logic
//
// TRICKS / INTERVIEW POINTS:
// - "Encapsulation != just private fields"
//      - It’s about controlled access + preserving object integrity.
// - Don’t make all fields public; use getters/setters where needed.
// - You can make a class "read-only" by:
//      - private fields
//      - only getters, no setters
// - Immutable classes (like String) are fully encapsulated + no setters.

class Student {
    // Private fields = data hiding
    private String name;
    private int age;
    private String email;

    // Constructor
    public Student(String name, int age, String email) {
        this.name = name;
        this.age = age;
        this.email = email;
    }

    // Getter for name (read-only)
    public String getName() {
        return name;
    }

    // Setter for name with validation
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            throw new IllegalArgumentException("Name cannot be empty");
        }
    }

    // Getter for age
    public int getAge() {
        return age;
    }

    // Setter for age with validation
    public void setAge(int age) {
        if (age > 0 && age < 150) {
            this.age = age;
        } else {
            throw new IllegalArgumentException("Invalid age");
        }
    }

    // Email: only getter (read-only after construction)
    public String getEmail() {
        return email;
    }
}

// ======================
// 4. POLYMORPHISM
//    4a) Method Overloading (compile-time)
//    4b) Method Overriding (runtime)
// ======================
// THEORY:
// - Polymorphism = "one interface, many forms".
// - Two types in Java:
//      1) Compile-time (static) polymorphism: method overloading
//      2) Runtime (dynamic) polymorphism: method overriding
//
// 4a) Method Overloading:
// - Same method name, different parameters (type/count/order).
// - Resolved at compile time based on arguments.
//
// TRICKS:
// - Overloading is NOT:
//      - same method name + same parameters + different return type (invalid)
// - You can overload with different number of parameters, or different types.
//
// 4b) Method Overriding:
// - Subclass provides specific implementation of a method defined in superclass.
// - Same name, same parameters, compatible return type.
// - Resolved at runtime based on actual object type.
//
// TRICKS:
// - Cannot override:
//      - static methods (they are belongs to class, not object)
//      - final methods
//      - private methods
// - @Override annotation is recommended (helps catch errors).
// - Overridden method cannot have more restrictive access than superclass method.

class Calculator {
    // Overloaded methods (compile-time polymorphism)
    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }
}

// ======================
// 5. ABSTRACTION AGAIN: INTERFACE (second form of abstraction)
// ======================
// THEORY:
// - Interface = pure abstraction (before Java 8: only abstract methods).
// - From Java 8+:
//      - can have default and static methods with body
// - From Java 9+:
//      - can have private methods
// - A class can implement multiple interfaces (multiple inheritance of type).
// - All methods in interface are:
//      - implicitly public and abstract (unless default/static)
// - Fields in interface are:
//      - implicitly public, static, final
//
// TRICKS:
// - Interface cannot have:
//      - constructors
//      - non-static/non-final/non-public fields (in practice, all are public static final)
// - A class can:
//      - extend one class
//      - implement many interfaces
// - Use interfaces when:
//      - you need multiple inheritance behavior
//      - you want to define a contract independent of class hierarchy

interface Payment {
    // Implicitly: public abstract void pay(double amount);
    void pay(double amount);

    // Constant field: implicitly public static final
    double TAX_RATE = 0.1;

    // Default method (Java 8+): can have body, can be overridden
    default void applyTax(double amount) {
        double tax = amount * TAX_RATE;
        System.out.println("Tax applied: " + tax);
    }

    // Static method in interface (Java 8+)
    static boolean isValidAmount(double amount) {
        return amount > 0;
    }
}

class CreditCardPayment implements Payment {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Credit Card: " + cardNumber);
    }

    // Can override default method if needed
    @Override
    public void applyTax(double amount) {
        double tax = amount * TAX_RATE * 0.5; // example: half tax
        System.out.println("Custom tax applied: " + tax);
    }
}

// ======================
// 6. CLASS & OBJECT (basic usage)
// ======================
// THEORY:
// - Class = blueprint/template for objects (fields + methods).
// - Object = instance of a class (actual entity in memory).
// - Used to model real-world entities in OOP.
//
// TRICKS:
// - Constructor is not a method; it’s used to initialize objects.
// - If you don’t write a constructor, Java provides a default no-arg constructor.
// - 'this' keyword:
//      - refers to current object
//      - used to access fields/methods of current object
//      - can call another constructor (constructor chaining)

public class OopsWithExample {

    public static void main(String[] args) {
        // ---------- Abstraction + Inheritance example ----------
        // Note: Cannot create Vehicle object directly (it's abstract)
        // Vehicle v = new Vehicle("Generic"); // ERROR

        Car car = new Car("Toyota", 200);
        Bike bike = new Bike(" Harley", true);

        // startEngine() is from Vehicle (regular method)
        car.startEngine();
        bike.startEngine();

        // drive() is abstract in Vehicle, implemented in Car/Bike (runtime polymorphism)
        car.drive();
        bike.drive();

        // getSpeedLimit() also overridden
        System.out.println("Car speed limit: " + car.getSpeedLimit());
        System.out.println("Bike speed limit: " + bike.getSpeedLimit());

        // Specific methods
        car.honk();
        bike.applyBell();

        // ---------- Encapsulation example ----------
        Student s = new Student("Shrishti", 21, "shrishti@example.com");
        System.out.println("Name: " + s.getName());
        System.out.println("Age: " + s.getAge());

        s.setAge(22); // validated
        System.out.println("Updated age: " + s.getAge());

        // s.setEmail(...) not allowed (no setter) -> read-only
        // s.setEmail("new@example.com"); // ERROR

        // ---------- Polymorphism: Overloading ----------
        Calculator calc = new Calculator();
        System.out.println("Add ints: " + calc.add(2, 3));
        System.out.println("Add doubles: " + calc.add(2.5, 3.1));
        System.out.println("Add 3 ints: " + calc.add(1, 2, 3));

        // ---------- Abstraction via Interface ----------
        Payment payment = new CreditCardPayment("1234-5678-9012");

        // pay() is abstract in interface, implemented in class
        payment.pay(1000);

        // applyTax() is default method in interface
        payment.applyTax(1000);

        // Static method in interface
        boolean valid = Payment.isValidAmount(500);
        System.out.println("Is amount valid? " + valid);

        // ---------- Runtime Polymorphism with Vehicles ----------
        // Using abstract base type to refer to different subclasses
        ArrayList<Vehicle> vehicles = new ArrayList<>();
        vehicles.add(car);
        vehicles.add(bike);

        for (Vehicle v : vehicles) {
            // Same method call, different behavior based on actual object
            v.drive();        // overridden
            v.startEngine();  // from superclass
        }
    }
}