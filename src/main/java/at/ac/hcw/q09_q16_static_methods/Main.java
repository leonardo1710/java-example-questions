package at.ac.hcw.q09_q16_static_methods;

/** Questions 9 and 16: static methods and inheritance. */
public class Main {

    public static void main(String[] args) {
        ScientificCalculator sci = new ScientificCalculator();
        Calculator calcRef = sci; // declared type Calculator, object is a ScientificCalculator

        System.out.println("=== 1. Question 9: static and instance methods cannot replace each other ===");
        // ScientificCalculator was not allowed to redeclare these (see the commented code there),
        // so it simply inherits both of them unchanged:
        System.out.println("  ScientificCalculator.info() -> " + ScientificCalculator.info());
        System.out.println("  sci.mode()                  -> " + sci.mode());

        System.out.println();
        System.out.println("=== 2. Question 16: static methods can be overloaded ===");
        System.out.println("  Calculator.add(1, 2)                   -> " + Calculator.add(1, 2));
        System.out.println("  Calculator.add(1.5, 2.5)               -> " + Calculator.add(1.5, 2.5));
        System.out.println("  Calculator.add(1, 2, 3)                -> " + Calculator.add(1, 2, 3));
        System.out.println("  ScientificCalculator.add(1.5, 2.5, 3)  -> " + ScientificCalculator.add(1.5, 2.5, 3));

        System.out.println();
        System.out.println("=== 3. Question 16: static methods are hidden, not overridden ===");
        System.out.println("  Calculator.name()           -> " + Calculator.name());
        System.out.println("  ScientificCalculator.name() -> " + ScientificCalculator.name());
        // Calling a static method through a variable is bad style, but shows the difference.
        // The declared type decides, not the object:
        System.out.println("  calcRef.name()              -> " + calcRef.name() + "  (object is a ScientificCalculator!)");
        // An overridden instance method behaves differently:
        System.out.println("  calcRef.describe()          -> " + calcRef.describe() + "  (overridden, the object decides)");

        System.out.println();
        System.out.println("=== 4. Question 16: a subclass static method calls a superclass static method ===");
        System.out.println("  ScientificCalculator.fullVersion() -> " + ScientificCalculator.fullVersion());
    }
}
