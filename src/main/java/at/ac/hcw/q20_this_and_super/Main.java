package at.ac.hcw.q20_this_and_super;

/** Question 20: this() and super() in constructors. */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== 1. this(...): one constructor calls another of the same class ===");
        System.out.println("  new Person(\"Anna\")");
        new Person("Anna");

        System.out.println();
        System.out.println("=== 2. super(...): the subclass constructor calls the superclass constructor ===");
        System.out.println("  new Student(\"Ben\", 21, \"S-1\")");
        new Student("Ben", 21, "S-1");

        System.out.println();
        System.out.println("=== 3. Never together in one constructor, but both run through a chain ===");
        System.out.println("  new Student(\"Clara\", \"S-2\")");
        Student clara = new Student("Clara", "S-2");
        // Student(String, String) --this(...)--> Student(String, int, String) --super(...)--> Person(String, int)
        // The output shows the constructor BODIES, so the end of the chain is printed first.

        System.out.println();
        System.out.println("=== 4. Java 25: validation before super(...) ===");
        try {
            new Student("Dan", 20, "");
        } catch (IllegalArgumentException e) {
            // Person(String, int) was never printed, because super(...) was never reached
            System.out.println("  rejected before Person was initialized: " + e.getMessage());
        }

        System.out.println();
        System.out.println("=== 5. A constructor runs exactly once per object ===");
        System.out.println("  clara = " + clara);
        // There is no way to call a constructor again on an existing object:
        // clara.Student("Clara", "S-3");
        //   -> error: cannot find symbol
        // A new 'new' always creates a NEW object:
        System.out.println("  new Student(\"Clara\", \"S-2\")");
        Student other = new Student("Clara", "S-2");
        System.out.println("  clara == other -> " + (clara == other));
    }
}
