package at.ac.hcw.q08_q11_q23_interface_conflicts;

import java.util.List;

/** Questions 8, 11 and 23: same methods in several interfaces, the diamond problem and default methods. */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== 1. Question 8: one method implements turnOn() of both interfaces ===");
        Smartphone smartphone = new Smartphone();
        Camera asCamera = smartphone;
        Phone asPhone = smartphone;
        asCamera.turnOn(); // the same method runs,
        asPhone.turnOn();  // no matter which interface type is used

        System.out.println();
        System.out.println("=== 2. Question 23: default methods add behaviour without breaking implementations ===");
        List<Shape> shapes = List.of(new Circle(1), new Square(2));
        for (Shape s : shapes) {
            System.out.println("  " + s.describe()); // Circle uses the default, Square overrides it
        }

        System.out.println();
        System.out.println("=== 3. Questions 11 + 23: two interfaces with the same default method ===");
        Pegasus pegasus = new Pegasus();
        Bird pegasusAsBird = pegasus;
        System.out.println("  pegasus.sound()          -> " + pegasus.sound());
        System.out.println("  pegasusAsBird.sound()    -> " + pegasusAsBird.sound() + "  (still Pegasus's version)");

        System.out.println();
        System.out.println("=== 4. Question 11: the more specific interface wins ===");
        Unicorn unicorn = new Unicorn();
        System.out.println("  unicorn.sound()          -> " + unicorn.sound() + "  (Horse is more specific than Animal)");
    }
}
