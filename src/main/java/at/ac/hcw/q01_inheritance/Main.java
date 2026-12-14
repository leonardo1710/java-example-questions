package at.ac.hcw.q01_inheritance;

import java.util.List;

/** Question 1: inheritance in Java. Runs the examples for all variants. */
public class Main {

    public static void main(String[] args) {
        Car car = new Car("VW", 5);
        ElectricCar eCar = new ElectricCar("Tesla", 5);
        Bicycle bike = new Bicycle("KTM");
        Smartphone phone = new Smartphone("Pixel");

        System.out.println("=== 1. Code reuse: inherited method drive() ===");
        car.drive(100);    // drive() is only defined in Vehicle, but still available
        eCar.drive(50);
        bike.drive(10);

        System.out.println();
        System.out.println("=== 2. Extending: new methods in the subclass ===");
        car.honk();
        eCar.honk();       // inherited from Car (multilevel)
        // bike.honk();    // compile error: Bicycle has no method honk()

        System.out.println();
        System.out.println("=== 3. Polymorphism: using subclasses as the superclass ===");
        List<Vehicle> fleet = List.of(car, eCar, bike);
        for (Vehicle v : fleet) {
            // static type is Vehicle, but the method of the actual class is executed
            System.out.println(v.describe() + " | drive: " + v.driveType());
        }

        System.out.println();
        System.out.println("=== 4. Multilevel inheritance: ElectricCar is a Car, a Vehicle and an Object ===");
        System.out.println("eCar instanceof ElectricCar: " + (eCar instanceof ElectricCar));
        System.out.println("eCar instanceof Car:         " + (eCar instanceof Car));
        System.out.println("eCar instanceof Vehicle:     " + (eCar instanceof Vehicle));
        System.out.println("eCar instanceof Object:      " + (eCar instanceof Object));
        System.out.println("eCar instanceof Chargeable:  " + (eCar instanceof Chargeable));
        printSuperclasses(eCar);

        System.out.println();
        System.out.println("=== 5. Interfaces: a common type across hierarchies ===");
        List<Chargeable> chargeables = List.of(eCar, phone);
        for (Chargeable c : chargeables) {
            c.charge();
        }

        System.out.println();
        System.out.println("=== 6. Every class inherits from Object ===");
        System.out.println("bike.toString()  (not overridden): " + bike);
        System.out.println("phone.toString() (overridden):     " + phone);

        // === What does NOT work (would not compile) ===
        // Vehicle v = new Vehicle("X");
        //     -> error: Vehicle is abstract; cannot be instantiated
        //
        // class AmphibiousVehicle extends Car, Bicycle { }
        //     -> error: a class can only extend ONE class (no multiple inheritance)
    }

    /** Prints the inheritance chain of an object up to Object. */
    private static void printSuperclasses(Object o) {
        StringBuilder chain = new StringBuilder();
        Class<?> c = o.getClass();
        while (c != null) {
            chain.append(c.getSimpleName());
            c = c.getSuperclass();
            if (c != null) {
                chain.append(" -> ");
            }
        }
        System.out.println("Inheritance chain: " + chain);
    }
}
